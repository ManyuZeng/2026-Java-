package Java.experiment.lab03;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class GenericRepositoryDemo {
    
    private static void check(boolean condition,String message){
        if(!condition){
            throw new AssertionError("断言失效："+message);
        }
    }

    public static void main(String[]args)throws Exception{
        String dir="lab03-data";
        new File(dir).mkdirs();

        String pointsFile=dir+File.separator+"points.dat";
        String studentsFile=dir+File.separator+"students.dat";
        String clusterFile=dir +File.separator+"cluster_model.dat";

        //例一：Point 持久化还原
        GenericRepository<Point> pointRepo=new GenericRepository<>();
        pointRepo.add(new Point(1,1.0,2.0));
        pointRepo.add(new Point(2,1.5,1.8));
        pointRepo.save(pointsFile);

        GenericRepository<Point>pointLoaded =new GenericRepository<>();
        pointLoaded.load(pointsFile);
        check(pointLoaded.getAll().size()==2,"Point 数量不一致");
        check(Math.abs(pointLoaded.getAll().get(0).getX()-1.0)<1e-6,
                "Point X 精度不一致");

        System.out.println("用例题1通过: Point持久化还原");


        // 例题2：同一仓储类跨实体通用
        GenericRepository<StudentRecord>studentRepo=new GenericRepository<>();
        studentRepo.add(new StudentRecord("2025001","张三",88.5));
        studentRepo.add(new StudentRecord("2025001","李四",92.0));
        studentRepo.save(studentsFile);

        GenericRepository<StudentRecord>studentLoaded=new GenericRepository<>();
        studentLoaded.load(studentsFile);
        check(studentLoaded.getAll().size()==2,"Student数量不一致");
        check("张三".equals(studentLoaded.getAll().get(0).getName()),"Student 内容不一致");

        //例3：Cluster Model深层状态还原，共500个点；
        List<Cluster>clusters=new ArrayList<>();
        Cluster c1=new Cluster(new Point(-1,0,0));
        Cluster c2=new Cluster(new Point(-1,10,10));

        for(int i=0;i<250;i++){
            c1.addPoint(new Point(i,i*0.01,i*0.02));
            c2.addPoint(new Point(250+i,10+i*0.01,10+i*0.02));
        }

        c1.updateCentroid();
        c2.updateCentroid();
        clusters.add(c1);
        clusters.add(c2);

        ClusterModel model =new ClusterModel(clusters);
        GenericRepository<ClusterModel>modelRepo=new GenericRepository<>();
        modelRepo.add(model);
        modelRepo.save(clusterFile);

        GenericRepository<ClusterModel>modelLoaded=new GenericRepository<>();
        modelLoaded.load(clusterFile);
        ClusterModel loadedModel=modelLoaded.getAll().get(0);

        check(loadedModel.getClusters().size()==2,"Cluster 数量不一致");
        int total =loadedModel.getClusters().stream().mapToInt(c ->c.getMembers().size()).sum();
        check(total==500,"总点数不是500");
        check(Math.abs(loadedModel.getClusters().get(0).getCentroid().getX()
                -c1.getCentroid().getX())<1e-6,"质心X精度不一致");
        
        System.out.println("用例3通过: ClusterModel 深层状态还原");

        //例题4：PECS通配符批量迁移
        GenericRepository<Point>pecsRepo=new GenericRepository<>();
        List<Point>producer=Arrays.asList(
            new Point(1,1,2),
            new Point(2,3,4)
        );
        pecsRepo.addAllForm(producer);

        List<Object>consumer=new ArrayList<>();
        pecsRepo.exporTo(consumer);

        check(pecsRepo.getAll().size()==2,"addAllFrom失败");
        check(consumer.size()==2,"exportTo失败");
        System.out.println("用例4通过:PECS通配符批量迁移");

        System.out.println("实验三全部通过测试");
    }
}
