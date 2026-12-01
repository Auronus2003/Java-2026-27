package unidad1.Repaso;

public class Exercicio2 {
    public static void main(String[] args) {
        int xoguete = 40;
        int contador = 0;
        int semana = 0;
        int total = 0;

        do {
            contador += 3;
            semana++;
            System.out.println("Semana " + semana + ": " + contador + " €");
            total += contador;
        } while (total <= xoguete);

        System.out.println("Total aforrado:" + total + " €");
        System.out.println("O neno pode mercar o xoguete despois de " + semana + " semanas");
    }
}
