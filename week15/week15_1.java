package week15;
import java.util.*;

public class week15_1 {
    //ArrayList: 数列
    public static void sampleMethod(){
        ArrayList <String> name1 =new ArrayList <String>();
        // ArrayList name2 =new ArrayList(); 
        // List name3=new ArrayList();

        name1.add("Ben");
      	name1.add("Cat");
      	name1.add(1, "Amy");
        name1.remove(3);
	    int count=name1.size();
        System.err.println(name1);
     	System.out.println("the size of name1 is "+count);

    }


    public static void main(String[] args) {
        
        sampleMethod();

    }
}
