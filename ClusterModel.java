package Java.experiment.lab03;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class ClusterModel implements Serializable{

    private static final long serialVersionUID=1L;

    private List<Cluster>clusters=new ArrayList<>();

    public ClusterModel(){

    }

    public ClusterModel(List<Cluster>clusters){
        if(clusters!=null){
            this.clusters.addAll(clusters);
        }
    }

    public List<Cluster>getClusters(){
        return clusters;
    }
    
}
