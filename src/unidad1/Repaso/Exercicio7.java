package unidad1.Repaso;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};
        String produto;
        int contador = 0, pos = 0;
        int cantidad = 0;
// Completar...
        do {
            System.out.println("Dime o nome do producto(FIN para rematar):");
            produto = sc.nextLine();

            System.out.println("Dime a cantidade que se desexa mercar:");
            cantidad = sc.nextInt();
            if (cantidad < 100 && cantidad > 0) {
                System.out.println("Cantidad: " + cantidad);

            } else {
                System.out.println("Cantidade non válida");
            }
        } while (!produto.equalsIgnoreCase("FIN"));

        System.out.println();
    }
}