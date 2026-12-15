package Java.experiment.experiment1;



public class ManhattanDistance implements DistanceMatric{
    @Override 
    public double calculate(Point p1,Point p2){
        return Math.abs(p1.getX()-p2.getX())
            +Math.abs(p1.getY()-p2.getY());
    }

    
}
