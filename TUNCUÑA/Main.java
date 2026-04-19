/*import java.util.Scanner ;
public class Main{
    public static void main(String[] args) {
        Scanner lee=new Scanner(System.in);
        long t=lee.nextLong();
        for(long i=1; i<=t; i++){
            long n=lee.nextLong(); //la casilla que le toco cae
            int sum = 0;
            int count = 1;
            int res=0;
            while (sum<n) {
                sum=sum+count;
                count++;
                res++;
            }
            if (sum==n) {
                System.out.println("Go On Bob "+res);
            }else{
                System.out.println("Better Luck Next Time");
            }
        }
    }
}*/

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        for (int i = 0; i < T; i++) {
            long N = scanner.nextLong();
            String result = canReachSquare(N);
            System.out.println(result);
        }
    }
    public static String canReachSquare(long N) {
        long k = 1;
        long sumOfMoves = 0;
        while (sumOfMoves < N) {
            sumOfMoves += k;
            if (sumOfMoves == N) {
                return "Go On Bob " + k;
            }
            k++;
        }
        return "Better Luck Next Time";
    }
}