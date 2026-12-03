package unidad1.Repaso;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        int cantidad = 0;

        // Completar…
        System.out.println("Modificación de stock...");
        System.out.print("Dame un nombre de producto: ");
        String producto = sc.nextLine();
        int i = 0;
        while (i < produtos.length && !produtos[i].equalsIgnoreCase(producto)) {
            i++;
        }

        if (i != produtos.length) {
            System.out.println("Producto no encontrado");
            do {
                System.out.println("Dime una nueva cantidad(0-100): ");
                cantidad = sc.nextInt();
            }while (cantidad < 0 || cantidad > 100);

        } else {
            cantidades[i] = cantidad;
            System.out.println("Cantidade modificada...");
        }


    }
}
