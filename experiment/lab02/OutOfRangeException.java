package Java.experiment.lab02;

public class OutOfRangeException extends CorruptedDataException{
    private final String axis;
    private final double value;
    private final double limit;

    public OutOfRangeException (int lineNumber,String axis,double value,double limit){
        super(lineNumber,String.format(
            "坐标 %s=%.2f 超出允许量程 [%.0f, %.0f]",axis,value,-limit,limit));
            this.axis=axis;
            this.value=value;
            this.limit=limit;
    }
    public String getAxis(){return axis;}

    public double getValue(){return value;}
    
    public double getLimit(){return limit;}

    
}
