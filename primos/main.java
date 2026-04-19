import java.util.Scanner;
public class main{
    public static void main(String[] args) {
        esprimomain();
    }

    

    public static void esprimomain()
    {
        int cnt=0;
        int max=50;
        boolean primo[]=new boolean[max+1];
        for(int i=1; i<=max;i++)
        {
            primo[i]=true;
        }
        primo[2]=primo[3]=true;
        for(int i=2; i<=max; i++)
        {
            if(primo[i])
            {
                for(int j=i+i; j<=max;j=j+i)
                {
                    primo[j]=false;
                }
            }
        }
        for(int i=1; i<=max;i++)
        {
            if(primo[i])
            {
                int to=i+2;
                if(primo[to])
                {
                    System.out.println(i+"  "+ to);
                }

        }
   

    }

    }
}