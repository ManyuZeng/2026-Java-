package Java.experiment.lab03;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class GenericRepository <T extends Serializable> implements Repository<T>{

    private List<T>memoryStore=new ArrayList<>();

    @Override
    public void add(T entity){
        if(entity !=null){
            memoryStore.add(entity);
        }
    }

    @Override
    public List<T> getAll(){
        return Collections.unmodifiableList(memoryStore);
    }

    public void addAllForm(List<? extends T> producerList){
        if(producerList !=null){
            memoryStore.addAll(producerList);
        }
    }

    public void exporTo(List<? super T>consumerList){
        if(consumerList !=null){
            consumerList.addAll(memoryStore);
        }
    }

    public void save(String filePath)throws IOException{
        try (ObjectOutputStream oos= new ObjectOutputStream(
            new BufferedOutputStream(new FileOutputStream(filePath)))){
            oos.writeObject(memoryStore);
            oos.flush();
            System.out.println("[持久化]成功写入"+memoryStore.size()+"个对象至："+filePath);
        }
    }
    @Override
    @SuppressWarnings("unchecked")
    public void load(String filePath) throws IOException,ClassNotFoundException{
        try(ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(filePath)))){
            Object obj=ois.readObject();
            if(!(obj instanceof List<?>)){
                throw new IOException("文件内容不是List类型,无法还原仓储数据");
            }
            this.memoryStore=(List<T>)obj;
            System.out.println("[恢复]成功从文件反序化还原"+memoryStore.size()+"个对象");
        }
    }
    
}
