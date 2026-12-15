package Java.experiment.lab02;
import java.util.*;
public final class QuadrantGrouper {
    private static final String[] ORDER={"Q1","Q2","Q3","Q4"};

    private QuadrantGrouper(){  };

    public static Map<String,List<Point>>groupByQuadrant(Collection<Point> points){
        Map<String,List<Point>> grouped =new LinkedHashMap<>();
        for(String q: ORDER){
            grouped.put(q,new ArrayList<>());
        }
        for (Point p: points){
            grouped.get(quadrantOf(p)).add(p);
        }
        return grouped;
    }

    /**判定单个点所属象限 */
public static String quadrantOf(Point p){
    double x=p.getX(),y=p.getY();
    if(x>=0&&y>=0)return"Q1";
    if(x<0&&y>=0)return"Q2";
    if(x<0&&y<0)return"Q3";
    return "Q4";
    }

}
