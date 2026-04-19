import java.util.Scanner;
import java.util.Vector;
public class Main{
    public static void main(String[] args) {
        Scanner lee = new Scanner(System.in);
        int t= lee.nextInt();
        t=t*2;
        Vector<Character> vec= new Vector<>();
        int c=0;
        for(int i=1; i<=t; i++ ){
            
            String ti= lee.next();
            for(char ch : ti.toCharArray()){
                vec.add(ch);
            }
            if(i%2==0){
              System.out.println(rama(vec));  
            vec.clear();
            }
                
            
        }
       
    }
    public static int rama(Vector<Character> vec){
        int c=0;
        Character last=vec.lastElement();
        int Value = Character.getNumericValue(last);
            for( int i = 0;i<=Value && i<vec.size();i++){
                Character ch = vec.get(i);
                if(ch.equals('P')){
                    c++;
                }
            }
        return c;
            
            
    }
}