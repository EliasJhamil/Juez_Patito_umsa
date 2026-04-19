import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner lee = new Scanner(System.in);
        
        int nNodos = lee.nextInt();
        int[][] G = new int[nNodos + 1][nNodos + 1];
        lee.nextLine();
        
        for (int i = 1; i <= nNodos; i++) {
            String[] v = lee.nextLine().split(" ");
            for (String v1 : v) {
                G[i][Integer.parseInt(v1)] = 1;
            }
        }

        for (int i = 1; i <= nNodos; i++) {
            for (int j = 1; j <= nNodos; j++) {
                System.out.print(G[i][j] + " ");
            }
            System.out.println();
        }

        int[] salida = new int[nNodos + 1];

        for (int i = 1; i <= nNodos; i++) {
            for (int j = 1; j <= nNodos; j++) {
                if (G[i][j] == 1) {
                    salida[i]++;
                }
            }
        }

        for (int i = 1; i < salida.length; i++) {
            System.out.println(salida[i] + " ");
        }

        // Mostrar vector con número de vecinos
        for (int i = 1; i < salida.length; i++) {
            System.out.println(salida[i] + "");
        }

        int men = Integer.MAX_VALUE;
        for (int i = 1; i < salida.length; i++) {
            if (men > salida[i])
                men = salida[i];
        }
        System.out.println("Número mínimo de vecinos: " + men);

        // Mostrar el número mínimo de vecinos
        for (int i = 1; i < salida.length; i++) {
            if (men == salida[i])
                System.out.println(i + "");
        }
    }
}