package week12;
// ap19

public class StepTracker {
    private int Threshold, NumOfActiveDays, TotalDays, TotalStep;
    public StepTracker(int minSteps){
        Threshold=minSteps;
        NumOfActiveDays=0;
        TotalDays=0;
        TotalStep=0;
    }

    public void addDailySteps(int Num){
        TotalDays++;
        TotalStep+=Num;
        if (Num>=Threshold) {
            NumOfActiveDays++;
        }
    } 

    public int activeDays(){
        return NumOfActiveDays;
    }

    public double averageSteps(){
        return (double) TotalStep/TotalDays;
    }
}
