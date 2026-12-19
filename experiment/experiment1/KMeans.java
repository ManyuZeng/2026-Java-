package Java.experiment.experiment1;
import java.util.ArrayList;
import java.util.List;
public class KMeans {
    private final int k;
    private final DistanceMatric matric;

    public KMeans(int k,DistanceMatric matric){
        this.k=k;
        this.matric=matric;
    }

    public List<Cluster> fit(List<Point>points,int maxIter,double tol){
        if(points==null||points.size()<k){
            throw new IllegalArgumentException("点数不能少于k");
        }

        List<Cluster>clusters =new ArrayList<>();

        for (int i=0;i<k;i++){
            Point p=points.get(i);
            clusters.add(new Cluster(new Point(-1,p.getX(),p.getY())));
        }

        for (int iter =1 ;iter<=maxIter; iter++ ){
            for(Cluster c:clusters){
                c.clear();
            }

            for(Point p:points){
                int bestIndex = 0;
                double bestDist=Double.MAX_VALUE;
                for(int i=0;i<clusters.size();i++){
                    double d=matric.calculate(p,clusters.get(i).getCentroid());
                    if(d<bestDist){
                        bestDist=d;
                        bestIndex = i;
                    }
                    
                }
                clusters.get(bestIndex).addPoint(p);
            }
                List<Point>oldCentroids=new ArrayList<>();
                for(Cluster c:clusters){
                   Point old=c.getCentroid();
                   oldCentroids.add(new Point(-1,old.getX(),old.getY()));
                }

                for(Cluster c: clusters){
                    c.updateCentroid();
                }
                double maxShift = 0;
                for(int i=0;i<clusters.size();i++){
                    double shift=matric.calculate(oldCentroids.get(i),clusters.get(i).getCentroid());
                    maxShift=Math.max(maxShift,shift );
                }

                System.out.printf("第%d轮,最大质心位移 = %.6f%n",iter,maxShift);

                if(maxShift<tol){break;}
            }                           
            
        

        return clusters;
    }

}
