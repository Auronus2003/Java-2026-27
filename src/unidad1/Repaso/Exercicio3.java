package unidad1.Repaso;

import java.util.Scanner;

public class Exercicio3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int numeroXogadores;
        int numeroPartidos;
        int golesXogador = 0;
        int totalGoles = 0;

        System.out.println("Dime o numero de xogadores: ");
        numeroXogadores = sc.nextInt();
        System.out.println("Dime o numero de partidos: ");
        numeroPartidos = sc.nextInt();
        System.out.println("Dime o numero de goles: ");

        for (int i = 1; i <= numeroXogadores; i++) {
            for (int j = 1; j <= numeroPartidos; j++) {
                System.out.print("Xogador " + i + ", " + " Partido " + j + " : ");
                golesXogador = sc.nextInt();
                totalGoles += golesXogador;
            }
        }
        System.out.println("Total de goles: " + totalGoles);
    }
}
