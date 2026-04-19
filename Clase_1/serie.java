
public class serie {

	public static void main(String[] args) {
		// DESCOMPOSICION DESDE LA IZQUIERDA
		System.out.println("DESCOMPOSICION DESDE LA IZQUIERDA");
		int n = 387;
		while (n > 0) {
			int dig = n % 10;
			System.out.println("digito:" + dig);
			n = n / 10;
		}
		// DESCOMPOSICION DESDE LA DERECHA
		System.out.println("DESCOMPOSICION DESDE LA DERECHA");
		n = 387;
		int cd = (int) Math.log10(n) + 1;
		System.out.println("\nCantidad de digitos: " + cd);
		while (n > 0) {
			int dig = n / (int) Math.pow(10, cd - 1);
			n = n % (int) Math.pow(10, cd - 1);
			System.out.println("digito:" + dig + " numero: " + n);
			cd--;
		}
		System.out.println("Composicion a la derecha");
		int m = 387;
		int dig = 9;

		m = m * 10 + dig;
		System.out.println("numero nuevo: " + m);

		System.out.println("Composicion desde la izquierda");
		m = 387;
		dig = 9;
		cd = (int) Math.log10(m) + 1;
		m = m * (int) Math.pow(10, cd) + dig;
		System.out.println("nuevo numero: " + m);

		// DETERMINAR SI UN NUMERO ES CAPICUA
		int num = 12121;
		int temp = num;
		int nuevo = 0; // Inicializamos nuevo a 0

		while (num > 0) {
			int digito = num % 10;
			num = num / 10;
			nuevo = nuevo * 10 + digito;
		}
		num = temp;
		if (num == nuevo)
			System.out.println("Es capicua");
		else
			System.out.println("No es capicua");
	}
}