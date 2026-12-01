package week13;

public class Sound {
    private int[] Sample;
    
    public int limitAmplitude(int limit)
    {
         int count=0;
         for (int i=0; i<Sample.length; i++){
            if (Sample[i]<=(0-limit)){
                Sample[i]=(0-limit);
                count++;
            } else if (Sample[i]>=limit){
                Sample[i]=limit;
                count++;
            } 
         }
         return count;
    }

    public void trimSilenceFromBeginning(){
        int i=0;
        while (true){
            if (Sample[i]==0) i++;
            else break;
        }
        int[] k=new int[Sample.length-i+1];
        for(int j=0; j<k.length; j++){
            k[j]=Sample[i];
            i++;
        }
    }

}
