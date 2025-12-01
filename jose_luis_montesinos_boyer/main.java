import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int num1 = sc.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int num2 = sc.nextInt();

        int inicio = Math.min(num1, num2);
        int fin = Math.max(num1, num2);

        int contador = 0;

        for (int i = inicio + 1; i < fin; i++) {
            if (i % 2 == 0) {
                contador++;
            }
        }

        System.out.println("Hay " + contador + " números pares entre " + num1 + " y " + num2 + ".");

        sc.close();
    }
}