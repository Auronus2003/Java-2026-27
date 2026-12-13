package unidad1.Repaso;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};
        String produto;
        int pos;
        int cantidad;
        double total = 0;

        System.out.println("Lista da compra...");
        do {
            System.out.print("Nome do produto (FIN para rematar): ");
            produto = sc.nextLine().trim();

            if (!produto.equalsIgnoreCase("FIN")) {
                // Buscar o produto sen distinguir maiúsculas/minúsculas
                pos = -1;
                for (int i = 0; i < produtos.length && pos == -1; i++) {
                    if (produtos[i].equalsIgnoreCase(produto)) {
                        pos = i;
                    }
                }

                if (pos == -1) {
                    System.out.println("Produto non atopado...");
                } else {
                    System.out.print("Cantidade: ");
                    cantidad = sc.nextInt();
                    sc.nextLine(); // consumir o resto da liña

                    if (cantidad < 1 || cantidad > cantidades[pos]) {
                        System.out.println("Cantidade non válida...");
                    } else {
                        cantidades[pos] -= cantidad;
                        total += cantidad * prezos[pos];
                    }
                }
            }
        } while (!produto.equalsIgnoreCase("FIN"));

        System.out.println();
        System.out.printf("Total a pagar: %.2f €%n", total);
    }
}