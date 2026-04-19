import java.util.Arrays;
import java.util.Scanner;

public class Main {
    //JHAMIL ELIAS MAMANI COLQUE CI9870322
    public static void main(String[] args) {
        int i=0;
        String[] cadena = { "Hola", "Manyula", " Jefe", "Amigo", "Alex" };
        Scanner scanner = new Scanner(System.in);


        System.out.println("EJERCICIO 1");
        int[] v={1,2,3,4,5,6};
        int[] v2={1,2,3,4,5,7};
        System.out.println("Cadenas iguales >>" + ejer1(v, v2));

        System.out.println("EJERCICIO 2");
        int[] lleno={1,2,3,4,5,6};
        int[] vacio=new int[6];
        int m=3;
        for(i=0; i<=lleno.length-1;i++){
            if(i<=m){
                vacio[i]=lleno[i];
            }
            System.out.println(vacio[i]);
        }

        System.out.println("EJERCICIO 3");
        int lol=6;
        int[] ve3=new int[10];
        for(i=0; i<=ve3.length-1;i++ ){
            ve3[i]=lol;
            System.out.println("["+ve3[i]+"]");
        }

        System.out.println("EJERCICIO 4");
        int ini=5;
        int fin=8;
        int[] ve4=new int[10];
        for(i=0;i<=ve4.length-1;i++)
        {
            if(i>=ini && i <=fin){
                ve4[i]=lol;
            }
            System.out.println("["+ve4[i]+"]");
        }




        System.out.println("EJERCICIO 5");
        
        String n = "Alex";
        if(metodo(cadena, n))
        {
            System.out.println("Existe");
        }


        System.out.println("EJERCICIO 6");
        int[] vector = {5, 2, 9, 1, 7};
        ordenar(vector);
        for(i=0; i<=vector.length-1;i++)
        {
            System.out.println(vector[i]);
            
        }
        
    }
    static boolean metodo(String[] v, String n){
        for (int i = 0; i <= v.length - 1; i++) {
            if (v[i].equals(n)){
                return true;
            }

        }
        return false;
    }

    static boolean ejer1(int v[], int v2[]){
        int counter=0;
        for(int i=0;i<=v.length-1;i++){
            if(v[i]==v2[1]){
                counter++;
            }
        }
        counter++;
        if (v.length==counter) {
            return true;
        }
        else{
            return false;
        }

    }

     public static void ordenar(int[] vector) {
        Arrays.sort(vector); 
        for (int i = 0; i < vector.length / 2; i++) {
            int temp = vector[i];
            vector[i] = vector[vector.length - 1 - i];
            vector[vector.length - 1 - i] = temp;
        }
    }
}