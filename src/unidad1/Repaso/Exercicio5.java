package unidad1.Repaso;

public class Exercicio5 {
    public static void main(String[] args) {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};
        int max = Integer.MIN_VALUE;
// Completar…
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > max) {
                max = cantidades[i];
            }
        }

        System.out.println("Produtos dos que hai máis unidades...");

        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] == max) {
                System.out.println(produtos[i] + ": " + cantidades[i] + " unidades");
            }

        }
    }
}
