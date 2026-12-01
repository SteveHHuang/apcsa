// 2023-frq-2
package week14;

public class Sign {
    private String Message;
    private int Width;
    
    public Sign(String Mess, int w){
        Message=Mess;
        Width=w;
    }

    public int numberOfLines(){
        int result=0;

        if (((double)Message.length()/Width)-(Message.length()/Width)==0) result=(Message.length()/Width);
        else result=(Message.length()/Width)+1;

        return result;
    }

    public String getLines(){
        if (Message.length()==0) return null;
        String result="";
        for (int i=0; i<numberOfLines()-1; i++){
            result+=(Message.substring(i*Width, (i+1)*Width)+";");
        }
        return result+Message.substring(Width*(numberOfLines()-1), Message.length());
    }
}
