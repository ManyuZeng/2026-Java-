package Java.experiment.experiment1;

public class EuclideanDistance implements DistanceMatric{
    @Override 
    public double calculate(Point p1,Point p2){
        double dx=p1.getX()-p2.getX();
        double dy=p1.getY()-p2.getY();
        return Math.sqrt(dx*dx+dy*dy);
    }
    
}
