import java.util.Scanner;
import java.util.Vector;;
public class Main{
    public static void main(String[] args) {
        Scanner lee = new Scanner(System.in);
        int n = lee.nextInt();
        Vector <Integer> vec= new Vector<>(); 
        for(int i = 0 ; i< n ; i++){

            int recorrido = 0;
            int cont=0;
            
            int num = lee.nextInt();
            vec.add(num);
            while (num!=0) {
                num=lee.nextInt();
                vec.add(num);
                if(vec.elementAt(recorrido)<vec.elementAt(recorrido+1)){
                    cont++;
                    
                }
                recorrido++;
            }
            System.out.println(cont); 
            cont=0;
            vec.clear();
        }

        

 }

}