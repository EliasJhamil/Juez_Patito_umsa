package practica;

import java.util.Scanner;
public class practica{

    public static void main(String[] args) {
        
        Scanner read=new Scanner(System.in);

        int a=read.nextInt();
        
        boolean primo[]=new boolean[a+1];
        primo[1]=false;

        for(int i=1; i<a; i++)
        {
            primo[i]=true;
        }
        primo[1]=primo[2]=primo[3]=true;
        for(int i=2; i<=a; i++)
        {
            if(primo[i])
            {
                for(int j=i+i; j<=a;j=j+i)
                {
                    primo[j]=false;
                }
            }
        }


        for(int i=1; i<=a; i++)
        {
            if(primo[i])
            {
                //if(truncable(i))
                {
                    System.out.println("El numero " + i+ "es truncable>> ");
                }

            }
        }

    }
    

    


}