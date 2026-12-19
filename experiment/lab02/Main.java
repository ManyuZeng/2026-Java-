package Java.experiment.lab02;

import java.io.IOException;
import java.util.*; 

public class Main {
    private static final String CORRUPTED_FILE="D:\\java代码\\Java\\Java\\experiment\\lab02\\data.txt";
    private static final String MULTI_FILE="D:\\java代码\\Java\\Java\\experiment\\lab02\\data2.txt";
    
    public static void main(String[]args){
        System.out.println("==========1.脏数据清洗===========");
        Set<Point>valid;
        try{
            valid = PointDataCleaner.cleanAndLoad(CORRUPTED_FILE);
        }catch(IOException e){
            System.err.println("[致命错误]文件访问失败："+e.getMessage());
            return;
        }
        valid.forEach(p ->System.out.println("    "+p));

        System.out.println("\n=============2.象限分组 +X降序============");
        try{
            Set<Point>pts=PointDataCleaner.cleanAndLoad(MULTI_FILE);
            Map<String,List<Point>> grouped=QuadrantGrouper.groupByQuadrant(pts);
            for(Map.Entry<String,List<Point>> entry: grouped.entrySet()){
                List<Point>list=new ArrayList<>(entry.getValue());
                Collections.sort(list,PointComparators.BY_X_DESC_THEN_Y_DESC);

                System.out.printf(" %s (%d 个点)%n",entry.getKey(),list.size());
                for(Point p:list){
                    System.out.printf("     %-26s距离原点=%.4f%n",p,p.distanceToOrigin());

                }
            }
        }catch(IOException e){
            System.err.println("[致命错误]文件访问失败："+e.getMessage());
        }
        //-------------------阶段 3:Comparable 自然排序---------------
        section("3.自然排序(Comparable:按到原点距离升序)");
        List<Point> natural=new ArrayList<>(valid);
        Collections.sort(natural);
        natural.forEach(p -> System.out.printf("  %-26s距离原点=%.4f%n",p,p.distanceToOrigin()));
    
    }
    private static void section(String title){
        System.out.println();
        System.out.println("=============="+title+"============");
    }    
}
