// Archivo: ContadorPares.java
import java.util.Scanner;

public class ContadorPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce el primer número (A):");
        int numA = scanner.nextInt();

        System.out.println("Introduce el segundo número (B):");
        int numB = scanner.nextInt();

        // Nos aseguramos de que numA es el menor para el bucle
        int menor = Math.min(numA, numB);
        int mayor = Math.max(numA, numB);

        int contadorPares = 0;

        // Bucle desde el número inmediatamente posterior al menor hasta el inmediatamente anterior al mayor (excluyéndolos)
        for (int i = menor + 1; i < mayor; i++) {
            if (i % 2 == 0) {
                contadorPares++;
            }
        }

        System.out.println("Entre " + numA + " y " + numB + " hay " + contadorPares + " números pares (excluyendo ambos números).");
    }
}