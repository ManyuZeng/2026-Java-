package Java.experiment.lab03;

import java.io.Serializable;
import java.util.Objects;
public class Point implements Serializable{

    private static final long serialVersionUID = 1L;

    private int id;
    private double x;
    private double y;

    public Point(){

    }

    public Point(int id,double x,double y){
        this.id=id;
        this.x=x;
        this.y=y;
    }

    public double getId(){return id;}
    public double getX(){return x;}
    public double getY(){return y;}

    @Override
    public boolean equals(Object o){
        if(this == o)return true;
        if(o== null|| getClass()!= o.getClass()) return false;
        Point point =(Point)o;
        return Math.abs(point.x-x)<1e-6&&Math.abs(point.y-y)<1e-6;
    }

    @Override
    public int hashCode(){
        return Objects.hash(Math.round(x*10000),Math.round(y*10000));
    }

    @Override
    public String toString(){
        return String.format("Point{id=%d,x=%.4f,y=%.4f}",id,x,y);
    }
    
}
