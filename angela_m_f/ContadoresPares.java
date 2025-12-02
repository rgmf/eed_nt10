package angela_m_f;
import java.util.Scanner;

public class ContadoresPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce el primer número (A): ");
        int numA = scanner.nextInt();
        System.out.print("Introduce el segundo número (B): ");
        int numB = scanner.nextInt();
        scanner.close();

        // Aseguramos que 'inicio' sea el menor y 'fin' el mayor para iterar
        int inicio = Math.min(numA, numB);
        int fin = Math.max(numA, numB);

        int contadorPares = 0;

        // Iniciamos el bucle desde el número después del menor (inicio + 1)
        // y terminamos antes del número mayor (fin), excluyendo ambos.
        for (int i = inicio + 1; i < fin; i++) {
            if (i % 2 == 0) {
                contadorPares++;
            }
        }

        System.out.println("Entre " + numA + " y " + numB + " (excluyéndolos), hay " + contadorPares + " números pares.");
    }
}