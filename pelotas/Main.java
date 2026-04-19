import java.util.Vector;

import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Long n = leer.nextLong();
        Vector<Long> pepe=new Vector<Long>();
        Vector<Long> pepa=new Vector<Long>();
        Vector<Long> total=new Vector<Long>();
        
        for(int i = 1 ; i<=n; i++){
            Long digi=leer.nextLong();
            if(digi%2==0){
                pepe.add(digi);
            }else{
                pepa.add(digi);
            }
        }
        
        Collections.sort(pepe, new Comparator<Long>() {

            @Override
            public int compare(Long o1, Long o2) {
                return (int) o1.compareTo(o2);
            }
            
        });
        total.addAll(pepe);
        
        Collections.sort(pepa,Collections.reverseOrder());
        //Collections.reverse(pepa);
        total.addAll(pepa);
        for(Long x : total){
            System.out.println(x);
        }

    }
}