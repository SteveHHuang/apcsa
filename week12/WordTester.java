package week12;
// ap20 String 
public class WordTester {
    /* returns a generated word consisting of one or more letters */
	public static String getWord(){
    // implementation not shown
    }

    /* determines whether fewer than 10 percent of n words examined start with firstLetter and are less than maxLength characters, as described in part(a) 
    precondition: firstLetter.length()=1, maxLength>0
    */
    public static Boolean wordChecker (String firstLetter, int maxLength, int n){
        // to be implemented in part(a)
        int count=0;
        for(int i=0;i<n;i++){
            String temp=getWord();
            if (temp.indexOf(firstLetter)==0 && temp.length()<=maxLength) count++; 
            
        }
        
        if ((double)count/n <0.1) return true;

        return false;
    }

    // there may be variables and other methods that are not shown
        

}
