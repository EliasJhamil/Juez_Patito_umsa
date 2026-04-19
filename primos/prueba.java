import java.util.Scanner;
public class prueba {

     

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int k=input.nextInt();
    int r=input.nextInt();
    boolean primo[] = cri(r);
    boolean sw= false;
    int len =0;
    for (int i = 2; i <=r; i++) {
        if (primo[i]) {

            
            int numero=i;
            int c=0;
            len = String.valueOf(i).length();

            while(numero>0 && len>1){
                int digito = numero%10;
                sw= verifi(digito,primo);


                if(sw){
                    c+=1;
                }
                numero/=10;
            }


            if(len == c){
             System.out.println(i);
            }
        }
    }
}


public static boolean verifi(int x,boolean[] primo){
    for (int i = 2; i <=primo.length-1; i++) {
        if (primo[i]) {
            if(i == x) return true;
        }
    }
    return false;
}



public static boolean[] cri(int max){
    boolean[] primo = new boolean[max+1];
    for(int i=1;i<=max;i++) primo[i]=true;
    primo[2]=primo[3]=true;
    
    for(int i=2;i<=max;i++){
        if(primo[i]){
            for(int j=i+i;j<=max;j=j+i){
                primo[j]=false;
            }
        }
    }
    return primo;
}



}