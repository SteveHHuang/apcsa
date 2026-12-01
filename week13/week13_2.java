package week13;

public class week13_2 {
    public static double ae(int[] arr){
        int x=0;

        for(int i: arr){
            if (i>90) x++;
        }
        return ((double) (x/arr.length))*100;
    }
}
