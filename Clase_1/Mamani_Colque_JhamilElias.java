

import java.util.Scanner;

public class Mamani_Colque_JhamilElias {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        int p = 1;
        int m = 1;
        int counter = 1;
        int n = read.nextInt();

        for (int i = 1; i <= n; i++) {
            if (counter % 2 != 0) {
                System.out.println(p * (-1));
                m++;
                p = p * m;
                counter++;
            } else {
                System.out.println(p);
                m++;
                p = p * m;
                counter++;
            }

        }
    }

}
