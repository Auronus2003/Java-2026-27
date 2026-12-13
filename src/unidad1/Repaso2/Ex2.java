package unidad1.Repaso2;

import java.util.Random;
import java.util.Scanner;

public class Ex2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[] diccionario = {"ORDENADOR", "PROGRAMACION", "ALGORITMO", "VARIABLE", "BUCLE"};
        int vidas = 6;

        String palabra = escollerPalabra(diccionario);
        char[] progreso = crearProgreso(palabra.length());

        System.out.println("Comeza o xogo do aforcado!");
        System.out.println();

        // TODO: bucle principal de la partida.
        // Pista: se repite mientras queden vidas Y la palabra no esté descubierta.
        // En cada vuelta:
        //   1. amosarEstado(progreso, vidas);
        //   2. char letra = pedirLetra();
        //   3. boolean acertou = descubrirLetra(palabra, progreso, letra);
        //   4. si acertó  -> "A letra X aparece na palabra."
        //      si no      -> "A letra X non aparece na palabra." y vidas--

        // TODO: al salir del bucle, llama a amosarFinal(palabra, ...).
        // Pista: para saber si ganó, usa palabraDescuberta(progreso).

        while (vidas > 0 && !palabraDescuberta(progreso)) {
            amosarEstado(progreso, vidas);
            char letra = pedirLetra();
            boolean acertou = descubrirLetra(palabra, progreso, letra);

            if (acertou) {
                System.out.println("A letra " + letra + " aparece na palabra.");
            } else {
                vidas--;
                System.out.println("A letra " + letra + " non aparece na palabra.");
                System.out.println("Vidas restantes: " + vidas);
            }
            System.out.println();
        }

        amosarFinal(palabra, palabraDescuberta(progreso));
    }

    /**
     * Devuelve una palabra aleatoria del diccionario.
     * Pista: new Random().nextInt(n) devuelve un número entre 0 y n-1.
     * Usa diccionario.length como n, así funciona con diccionarios de cualquier tamaño.
     */
    public static String escollerPalabra(String[] diccionario) {
        // TODO
        Random aleatorio = new Random();
        int posicion = aleatorio.nextInt(diccionario.length);
        return diccionario[posicion];
    }

    /**
     * Crea un array de caracteres de ese tamaño, todo relleno de '_'.
     * Pista: new char[tamano] y un for para rellenarlo.
     */
    public static char[] crearProgreso(int tamano) {
        // TODO
        char[] progreso = new char[tamano];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        return progreso;
    }

    /**
     * Muestra "Palabra: _ _ A _" (con un espacio tras cada carácter) y,
     * en otra línea, "Vidas restantes: X".
     * Pista: recorre el array con un for e imprime con System.out.print.
     */
    public static void amosarEstado(char[] progreso, int vidas) {
        // TODO
        System.out.print("Palabra: ");
        for (int i = 0; i < progreso.length; i++) {
            System.out.print(progreso[i] + " ");
        }
        System.out.println();
        System.out.println("Vidas restantes: " + vidas);
        System.out.println();
    }

    /**
     * Pide una letra hasta que el usuario escriba un único carácter alfabético.
     * Devuelve la letra en mayúscula.
     * Pistas:
     * - lee con sc.nextLine() dentro de un do-while;
     * - es válida si texto.length() == 1 y Character.isLetter(texto.charAt(0));
     * - el diccionario está en mayúsculas, así que usa Character.toUpperCase(...).
     */
    public static char pedirLetra() {
        // TODO
        String texto;
        boolean valida;
        do {
            System.out.print("Introduce unha letra: ");
            texto = sc.nextLine();
            valida = texto.length() == 1 && Character.isLetter(texto.charAt(0));
            if (!valida) {
                System.out.println("Debes introducir un único carácter alfabético.");
            }
        } while (!valida);

        return Character.toUpperCase(texto.charAt(0));
    }

    /**
     * Si la letra está en la palabra, la escribe en TODAS sus posiciones
     * del array progreso y devuelve true. Si no está, devuelve false.
     * Pista: recorre palabra con charAt(i); cuando coincida con la letra,
     * haz progreso[i] = letra y marca una variable boolean. No pares en la primera.
     */
    public static boolean descubrirLetra(String palabra, char[] progreso, char letra) {
        // TODO
        boolean acertou = false;
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                progreso[i] = letra;
                acertou = true;
            }
        }
        return acertou;
    }

    /**
     * Devuelve true si ya no queda ningún '_' en el array progreso.
     * Pista: recorre el array y, si encuentras un '_', devuelve false ya.
     * Si termina el recorrido sin encontrarlo, devuelve true.
     */
    public static boolean palabraDescuberta(char[] progreso) {
        // TODO
        for (int i = 0; i < progreso.length; i++) {
            if (progreso[i] == '_') {
                return false;
            }
        }
        return true;
    }

    /**
     * Muestra el mensaje final.
     * Pista: si vitoria es true -> "Parabéns! Descubríches a palabra." y "Vitoria!".
     * Si es false -> avisa de la derrota y muestra la palabra secreta.
     */
    public static void amosarFinal(String palabra, boolean vitoria) {
        // TODO
        if (vitoria) {
            System.out.print("Palabra: ");
            for (int i = 0; i < palabra.length(); i++) {
                System.out.print(palabra.charAt(i) + " ");
            }
            System.out.println();
            System.out.println();
            System.out.println("Parabéns! Descubríches a palabra.");
            System.out.println("Vitoria!");
        } else {
            System.out.println("Derrota! Esgotaches as vidas.");
            System.out.println("A palabra secreta era: " + palabra);
        }
    }
}