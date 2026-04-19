package MCD;

public class MCD {
    /*public static int mcd(int a, int b)
    {
        int r=1;
        int capa=0;
        int capa2=0;
        if (a>b) {
            while (r!=0) {
                r=a/b;
                capa2=a;
                a=b;
                capa=b;
                b=r;
                
            }
            return capa;
        }
        else{
            return a;
        }   
    }
    */

    public static int recursivida(int x, int y)
    {
        
        if(y==0)
        {
            return x;
        }
        else{
        return recursivida(y,x%y);  
        }
        
    }
    public static void main(String[] args) {
        
        System.out.println(recursivida(731, 3));
    }
    
}
