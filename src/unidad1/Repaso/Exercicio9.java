package unidad1.Repaso;

import java.util.Random;

public class Exercicio9 {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        int valor = 5;

        int cerosRetornados = aleatorios(numeros, valor);
        int cerosNoArray = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == 0) {
                cerosNoArray++;
            }
        }

        System.out.println("Valor retornado polo método: " + cerosRetornados);
        System.out.println("Número de ceros que contén o array: " + cerosNoArray);
    }

    static int aleatorios(int[] array, int valor) {
        Random random = new Random();
        int ceros = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(valor + 1);
            if (array[i] == 0) {
                ceros++;
            }
        }
        return ceros;
    }
}
