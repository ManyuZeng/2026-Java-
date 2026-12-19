package lab04;

import java.io.*;
import java.util.concurrent.Future;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.net .Socket;
import java.net.ServerSocket;
public class ConcurrentClusterServer {
    private static final int PORT = 8888;

    private static final ExecutorService clientPool=new ThreadPoolExecutor(4,16,
        60L,TimeUnit.SECONDS,new ArrayBlockingQueue<>(100),
         new ThreadPoolExecutor.CallerRunsPolicy());

    private static final int CPU_CORES=Runtime.getRuntime().availlableProcessors();
    private static final ExecutorService computePool = Executors.newFixedThreadPool(Math.max(2,CPU_CORES));

    public static void main(String []args)throws IOException{
        ServerSocket serverSocket=new ServerSocket(PORT);
        System.out.println("---聚类计算高并发服务器已启动，监听端口："+PORT);

        while (true){
            Socket clientSocket =serverSocket.accept();
            System.out.println("[新连接接入]来自："+clientSocket.getRemoteSocketAddress());
            clientPool.execute(new ClientHandler(clientSocket));
        }


        static class ClientHandler implements Runnable{
            private final Socket socket;

            public ClientHandler(Socket socket){
                this.socket=socket;
            }

            @Override
            public void run(){
                try(BufferedReader reader=new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))
                PrintWriter writer=new PrintWriter(socket.getOutputStream(),true)){

                writer.println("CONNECT_ACK: 欢迎连接聚类计算引擎，请输入点数据行(以 END 结束):");
                List<Point>points=new ArrayList<>();
                String line;
                while ((line = reader .readline()) !=null&& !line.equalsIgnoreCase("END")){
                    line = line.trim();
                    if(line.isEmpty())continue;

                    String []parts=line.split("\\s+");
                    if(parts.length==2){
                        try{
                            double x= Double.parseDouble(parts[0]);
                            double y= Double.parseDouble(parts[1]);
                            points.add(new Point(-1,x,y));
                        }catch(NumberFormatException e){
                            writer.println("WARN: 跳过非法数据行 -> " + line);
                        }
                    }
                }

                if(points.isEmpty()){
                    writer.println("RESULT: 没有有效点，无法计算质心");
                    return;
                }
                long start =System.currentTimeMillis();
                Point centroid =parallelComputerCentroid(points);
                long cost =System.currentTimeMillis()-start;

                writer.printf("RESULT: 成功计算 %d 个点，质心为 (%.2f, %.2f)，耗时 %d ms%n",
                        points.size(), centroid.getX(), centroid.getY(), cost);
                }catch(Exception e){
                    System.err.println("处理客户端通信异常: " + e.getMessage());
                }
            }




            private Point parallelComputeCentroid(List<Point> list)throws Exception{
                int n=list.size();
                int threads=Math.min(Math.max(2, CPU_CORES), n);
                int chunkSize=(int)Math.ceil(n*1.0/threads);

                List<Future<double[]>> futures =new ArrayList<>();

                //1.切片并提交任务

                for(int i=0;i<n;i+=chunkSize){
                    int end =Math.min(i+chunkSize,n);
                    List<Point>slice=new ArrayList<>(list.subList(i,end));
                    futures.add(computePool.submit(new PartialCentroidTask(slice)));
                }

                //2.汇总所有切片
                double totalX=0.0;
                double totalY=0.0;
                long totalCount=0;
                for(Future<double[]>future:futures){
                    double[] r=future.get();
                    totalX+=r[0];
                    totalY+=r[1];
                    totalCount+=(long)r[2];
                }

                //3.计算整体质心
                return new Point(-1,totalX/totalCount, totalY/totalCount);
            }
        }
    }
}

