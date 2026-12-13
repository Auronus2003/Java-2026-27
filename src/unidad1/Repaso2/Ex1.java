package unidad1.Repaso2;

import java.util.Scanner;

public class Ex1 {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        String nome;
        String contrasinal = "";

        System.out.println("Introduce o teu nome completo: ");
        nome = sc.nextLine();

        comprobarContrasinal(contrasinal);

        String nomeSen = nome.trim();
        String nomeLimpo = "";
        for (int i = 0; i < nomeSen.length(); i++) {
            char c = nomeSen.charAt(i);
            if (c != ' ' || nomeSen.charAt(i - 1) != ' ') {
                nomeLimpo += c;
            }
        }

        // Primeiro apelido: o texto entre o primeiro e o segundo espazo
        int espazo1 = nomeLimpo.indexOf(' ');
        int espazo2 = nomeLimpo.indexOf(' ', espazo1 + 1);
        String apelido;
        if (espazo2 == -1) {
            apelido = nomeLimpo.substring(espazo1 + 1);
        } else {
            apelido = nomeLimpo.substring(espazo1 + 1, espazo2);
        }

        // Xerar o identificador
        String identificador = (nomeLimpo.charAt(0) + apelido).toLowerCase();
        identificador = identificador.replace('á', 'a').replace('é', 'e').replace('í', 'i')
                .replace('ó', 'o').replace('ú', 'u').replace('ñ', 'n');
        identificador += identificador.length();

        System.out.println("Nome completo: " + nomeLimpo);
        System.out.println("Identificador xerado: " + identificador);
    }

    public static void comprobarContrasinal(String contrasinal) {
        boolean contrasinalValido;

        do {
            boolean mayus = false, minus = false, digit = false, espacios = false;

            System.out.print("Introduce o contrasinal: ");
            contrasinal = sc.nextLine();
            boolean longitud = contrasinal.length() >= 8;

            for (int i = 0; i < contrasinal.length(); i++) {
                char c = contrasinal.charAt(i);
                if (Character.isLowerCase(c)) {
                    minus = true;
                }
                if (Character.isUpperCase(c)) {
                    mayus = true;
                }
                if (Character.isDigit(c)) {
                    digit = true;
                }
                if (Character.isSpaceChar(c)) {
                    espacios = true;
                }
            }

            contrasinalValido = longitud && mayus && minus && digit && !espacios;

            if (!contrasinalValido) {
                System.out.println("Contrasinal non válido:");
                if (!longitud) {
                    System.out.println("- Debe ter polo menos 8 caracteres.");
                }
                if (!mayus) {
                    System.out.println("- Debe conter polo menos unha letra maiúscula.");
                }
                if (!minus) {
                    System.out.println("- Debe conter polo menos unha letra minúscula.");
                }
                if (!digit) {
                    System.out.println("- Debe conter polo menos un díxito.");
                }
                if (espacios) {
                    System.out.println("- Non pode conter espazos en branco.");
                }
                System.out.println();
            }
        } while (!contrasinalValido);

        System.out.println("Contrasinal válido!");

    }
}