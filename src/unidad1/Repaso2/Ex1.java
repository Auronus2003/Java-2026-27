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
        boolean mayus = false, minus = false, contrasinalValido = false, digit = false , espacios = false;
        do {
            System.out.println("Introduce o contrasinal: ");
            contrasinal = sc.nextLine();
            for (int i = 0; i < contrasinal.length(); i++) {
                if (Character.isLetter(i)) {
                    if (Character.isLowerCase(contrasinal.charAt(i))) {
                        minus = true;
                    } else {
                        System.out.println("Debe conter polo menos unha letra maiúscula.");
                    }
                    if (Character.isUpperCase(contrasinal.charAt(i))) {
                        mayus = true;
                    } else  {
                        System.out.println("Debe conter polo menos unha letra minúscula.");
                    }
                } else {
                    System.out.println("Debe conter polo menos unha letra.");
                }
                if (Character.isDigit(i)) {
                    digit = true;
                } else {
                    System.out.println("Debe conter polo menos un díxito.");
                }

                if (!Character.isSpaceChar(i)) {
                    espacios = true;
                }else {
                    System.out.println("Non pode conter espazos en branco.");
                }

                if (contrasinal.length() == 8) {
                    contrasinalValido = true;
                } else {
                    System.out.println("Debe ter polo menos 8 caracteres.");
                }
            }
        } while (!contrasinalValido || !espacios || !digit);

    }
}
