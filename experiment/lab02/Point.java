package Java.experiment.lab02;

import java.io.Serializable;
import java.util.Objects;
public class Point implements Comparable<Point>,Serializable{
    private static final long serialVersionUID=1L;

    private static final double EPS=1e-6;
    private static final double HASH_SCALE=10000.0;

    private int id;
    private final double x;
    private final double y;

    public Point (int id,double x,double y){
        this.id=id;
        this.x=x;
        this.y=y;
    }

    public Point (double x,double y){
        this(-1,x,y);
    }

    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public double getX(){return x;}
    public double getY(){return y;}

    public double distanceToOrigin(){
        return Math.sqrt(x*x+y*y);
    }
    public double distanceSqToOrigin(){
        return x*x+y*y;
    }

    //--------------------equal/hashCode-----------------
    @Override 
    public boolean equals(Object o){
        if(this==o)return true;
        if(o==null||getClass()!=o.getClass())return false;
        Point other =(Point )o;
        return Math.abs (other.x-x)<EPS &&Math.abs(other.y-y)<EPS;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(Math.round(x*HASH_SCALE),Math.round(y*HASH_SCALE));

    }

    //----------------------Comparable------------------
     public int compareTo(Point other) {
        // 默认自然排序：按到原点距离平方升序
        return Double.compare(this.distanceSqToOrigin(), other.distanceSqToOrigin());
    }

    @Override
    public String toString() {
        return String.format("Point{id=%d, x=%.2f, y=%.2f}", id, x, y);
    }
}
