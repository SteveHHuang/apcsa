package week14;


public class PhoneNumber {
    private int stateNumber,cityNumber,seqNumber;

    public PhoneNumber(){
        stateNumber=(int)Math.random()*1000;
        cityNumber=(int)Math.random()*655;
        seqNumber=(int)Math.random()*10000;   
    }

    public int getStateNumber(){
        return stateNumber;
    }
    public int getCityNumber(){
        return cityNumber;
    }
    public int getSeqNumber(){
        return seqNumber;
    }

    public void printNumber(){
        System.out.println(getStateNumber()+"-"+getCityNumber()+"-"+getSeqNumber());
    }
}
