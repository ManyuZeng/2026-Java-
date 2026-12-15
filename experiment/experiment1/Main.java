package Java.experiment.experiment1;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args)throws IOException{
        List<Point>points= readPoints("D:\\java代码\\Java\\Java\\experiment\\experiment1\\input_points.txt");

        runAndWrite(
                "EuclideanDistance",
                new KMeans(2, new EuclideanDistance()),
                points,
                "output_euclidean.txt"
        );

        runAndWrite(
                "ManhattanDistance",
                new KMeans(2, new ManhattanDistance()),
                points,
                "output_manhattan.txt"
        );
            
    }

    private static List<Point> readPoints(String path)throws IOException{
        List<Point>points=new ArrayList<>();
        try(Scanner scanner =new Scanner(new File(path))){
            int id=0;
            while(scanner.hasNextLine()){
                String line=scanner.nextLine().trim();
                if(line.isEmpty()){
                    continue;
                }
                String[] parts = line.split("\\s+");
                if(parts.length!=2){
                    throw new IllegalArgumentException("输入行格式错误："+ line);

                }
                double x=Double.parseDouble(parts[0]);
                double y=Double.parseDouble(parts[1]);
                points.add(new Point(id++,x,y));
            }
        }
        return points;

    }
    private static void runAndWrite(String strategyName,KMeans kmeans,List<Point>points,String outputPath)throws IOException{
        System.out.println("======当前策略："+strategyName+"=======");

        List<Cluster>clusters=kmeans.fit(points,100,1e-6);

        try(PrintWriter writer=new PrintWriter(new FileWriter(outputPath))){
            writer.println("策略："+strategyName);

            for (int i = 0; i < clusters.size(); i++) {
                Cluster cluster = clusters.get(i);
                String line = String.format(
                        "簇%d: centroid=(%.2f, %.2f), members=%s",
                        i,
                        cluster.getCentroid().getX(),
                        cluster.getCentroid().getY(),
                        cluster.getMembers()
                );
                System.out.println(line);
                writer.println(line);
            }
        }

        System.out.println("结果已写入："+outputPath);
        System.out.println();
    }
}

    

