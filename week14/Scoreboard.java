// 2024frq-2
package week14;

public class Scoreboard {
    private String Name1, Name2;
    private Boolean isN1;
    private int Score1, Score2;
    
    public Scoreboard(String N1, String N2){
        Name1=N1;
        Name2=N2;
        Score1=0;
        Score2=0;
        isN1=true;
    }

    public void recordPlay(int Score){
        if (isN1) Score1+=Score;
        else Score2+=Score;

        if (Score==0){
            if (isN1) isN1=false;
            else isN1=true;
        }
    }

    public String getScore(){
        if (isN1) {
            return Score1+"-"+Score2+"-"+Name1;
        }
        return Score1+"-"+Score2+"-"+Name2;
    }

}
