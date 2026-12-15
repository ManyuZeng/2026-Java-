package Java.experiment.lab03;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Cluster implements Serializable {

    private static final long serialVersionUID = 1L;

    private Point centroid;
    private List<Point>members = new ArrayList<>();

    public Cluster(){

    }

    public Cluster(Point initialCentroid){
        if(initialCentroid != null){
            this.centroid=new Point(-1,initialCentroid.getX(),initialCentroid.getY());
        }
    }

    public void addPoint(Point p){
        if(p!=null){
            members.add(p);
        }
    }

    public void clear(){
        members.clear();
    }

    public void updateCentroid(){
        if(members.isEmpty()){
            return;
        }
        double sumX=0;
        double sumY=0;
        for(Point p:members){
            sumX+=p.getX();
            sumY+=p.getY();
        }
        this.centroid=new Point(-1,sumX/members.size(),sumY/members.size());
    }

    public Point getCentroid(){
        return centroid;
    }

    public List<Point> getMembers(){
        return members;
    }

}
