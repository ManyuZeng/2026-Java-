package Java.experiment.lab03;

import java.io.Serializable;
public class StudentRecord implements Serializable{
    private static final  long serialVersionUID=1L;

    private String studentId;
    private String name;
    private double score;

    public StudentRecord(){

    }

    public StudentRecord(String studentId,String name,double score){
        this.studentId=studentId;
        this.name=name;
        this.score=score;
    }

    public String getStudentId(){return studentId;}
    public String getName(){return name;}
    public double getScore(){return score;}

    @Override
    public String toString(){
        return "StudentRecord{"+"studentId='"+studentId+'\''+",name='"+name+'\''+
            ",score="+score+'}';
    }
}
