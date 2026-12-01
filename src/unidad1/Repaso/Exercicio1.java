package unidad1.Repaso;

public class Exercicio1 {
    static void main() {
        int euro = 0;
        int total = 0;
        for (int i = 1; i <= 30; i++) {
            euro++;
            System.out.println("Día " + i + ": " + euro + " €");
            total += euro;
        }

        System.out.println("Total aforrado: " + total + " €");
    }
}
