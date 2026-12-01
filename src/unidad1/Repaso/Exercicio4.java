package unidad1.Repaso;

import java.util.Scanner;

public class Exercicio4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int numero;
        boolean continuar = false;

        do {
            System.out.println("Introduce un numero (0 para rematar): ");
            numero = sc.nextInt();
            for (int i = numero; i > 0; i-- ) {
                System.out.print(" " + i);
                continuar = true;
            }
        }while (continuar);
        System.out.println("Fin del programa.");
    }
}
