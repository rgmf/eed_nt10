/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eed;

import java.util.Scanner;

/**
 *
 * @author simiva2
 */
public class Eed {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer nuumero: ");
        int n1 = sc.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int n2 = sc.nextInt();

        int mayor = 0;
        int menor = 0;

        if (n1 > n2) {
            mayor = n1;
            menor = n2;
        } else if (n1 < n2) {
            mayor = n2;
            menor = n1;
        } else {
            mayor = n1;
            menor = n2;
        }
        
        int resultado = mayor - menor - 1;

        System.out.println("La cantidad de numero pares que hay entre ambos nu"
                + "meros es: " + resultado / 2);

    }

}
