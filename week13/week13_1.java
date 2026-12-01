package week13;

public class week13_1 {
    public static void main(String[] args) {
        double a[] = new double[15];
        for (int i=0; i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();


        double[] b = new double[15];
        for (int i=0; i<b.length;i++){
            System.out.print(b[i]+" ");
        }
        System.out.println(); 


        double[] c={1,2,3,4,5};
        for (int i=0; i<c.length;i++){
            System.out.print(c[i]+" ");
        }
        System.out.println();


        int d[];
        d=new int[5];
        for (int i=0; i<d.length;i++){
            System.out.print(d[i]+" ");
        }
        System.out.println();


        double[] e={1,2,3,4,5};
        System.out.print(e[3]+" ");

        int[] f;
        // f=new int[5]{3,4,5,6,7}; Incorrct declaration
        f=new int[]{3,4,5,6,7};  
        

    }
}
