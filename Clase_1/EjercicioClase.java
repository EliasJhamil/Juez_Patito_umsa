import java.util.Scanner; 
public class EjercicioClase{
   
    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        Long n=read.nextLong();
        for(long i=1; i*i<=n; i++)
        {
            if (n%i==0) {
                System.out.println(i+ " >> es divisior de "+ n);
                System.out.println((Long)n/i+" >> es divisor de "+ n);
            }
            
        }
    }
    
}
