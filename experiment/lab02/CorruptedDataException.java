package Java.experiment.lab02;

public class CorruptedDataException extends Exception{
    public final int lineNumber;

    public CorruptedDataException(int lineNumber,String message){
        super("第"+lineNumber+"行数据解析失败："+message);
        this.lineNumber=lineNumber;

    }

    public CorruptedDataException(int lineNumber,String message,Throwable cause){
        super("第"+lineNumber+"行数据解析失败: "+message,cause);
        this.lineNumber=lineNumber;
    }

    public int getLineNumber(){
        return lineNumber;
    }

}

