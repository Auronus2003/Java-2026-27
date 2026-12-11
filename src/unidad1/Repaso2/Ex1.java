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
    }

    public static void comprobarContrasinal(String contrasinal) {
        boolean mayus = false, minus = false, contrasinalValido = false, digit = false, espacios = false, longitud = contrasinal.length() >= 8;
        do {
            System.out.println("Introduce o contrasinal: ");
            contrasinal = sc.nextLine();
            for (int i = 0; i < contrasinal.length(); i++) {
                if (Character.isLetter(contrasinal.charAt(i))) {
                    if (Character.isLowerCase(contrasinal.charAt(i))) {
                        minus = true;
                    }
                    if (Character.isUpperCase(contrasinal.charAt(i))) {
                        mayus = true;
                    }
                    if (Character.isDigit(contrasinal.charAt(i))) {
                        digit = true;
                    }
                }

                if (Character.isSpaceChar(contrasinal.charAt(i))) {
                    espacios = true;
                }
                if (contrasinal.length() <= 9) {
                    longitud = true;
                }
            }

            System.out.println("Contrasinal non válido!");
            if (!minus) {
                System.out.println("Debe conter polo menos unha letra minúscula.");
            }
            if (!mayus) {
                System.out.println("Debe conter polo menos unha letra maiúscula.");
            }
            if (!digit) {
                System.out.println("Debe conter polo menos un díxito.");
            }
            if (espacios) {
                System.out.println("Non pode conter espazos en branco.");
            }
            if (!longitud){
                System.out.println("Debe ter polo menos 8 caracteres.");
            }
        } while (contrasinalValido);
    }
}