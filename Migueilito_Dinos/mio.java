import java.util.Scanner;
public class mio{
    //N = # de dinosaurios
    //Q= # de rondas

    public static void main(System[] args) {
        Scanner leer=new Scanner(System.in);

        int n=leer.nextInt(); //numero de dinosaurios
        int[] dino=new int[n+1];
        int i=1;
        while (i<=n) {
            dino[i]=leer.nextInt();
            i++;
        }
        int q=leer.nextInt(); //nuemero de rondas
        //
        int[] poder= new int[q+1];
        for(int j=1;j<=q;j++)
        {
            // se mete el poder de miguelito en cada ronda
            poder [j]= leer.nextInt();
        }for(int j=1;j<=q;j++)
        {
            // se mete el poder de miguelito en cada ronda
            batalla(dino, poder);
        }
        System.out.println("JhAMIL GAY");

    }
//entra el vector con el poder de cada dino y la capacidad de cada ronda
    static void batalla(int[] d, int[] poder){
        int i=0;
        while (i<=poder.length) {
            sumatoria(d, poder);

        }
    }
    
    static void sumatoria(int[] d, int[] poder){
        int l=0;
        int total=0;
        for(int i=1; i<= poder.length; i++)
        {
            while (d[l]<=poder[i]) {
                total=total+d[l];
                l++;
        
        }
        System.out.println(poder[i] +" "+ total);

    }
}}
