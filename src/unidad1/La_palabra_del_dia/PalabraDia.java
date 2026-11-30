package unidad1.La_palabra_del_dia;

import java.util.Random;
import java.util.Scanner;

public class PalabraDia {
    static final Scanner sc = new Scanner(System.in);
    static final int MAX_INTENTOS = 5;
    static final String NEGRO = "\u001b[30m";
    static final String VERMELLO = "\u001b[31m";
    static final String VERDE = "\u001b[32m";
    static final String AMARELO = "\u001b[33m";
    static final String AZUL = "\u001b[34m";
    static final String MAGENTA = "\u001b[35m";
    static final String CYAN = "\u001b[36m";
    static final String BRANCO = "\u001b[37m";
    static final String RESET = "\u001B[0m";
    static final String[] dicionario = {
            "ABRIL", "ABRIR", "ACHAR", "AGUDO", "ALDEA", "ALTAR", "ALZAR", "AMENO", "AMIGO", "AMPLO", "ANCHO", "ANDAR", "ANUAL", "ARDER", "ARENA", "ARROZ", "ASTRO", "AVARO", "AVISO", "BATER", "BEBER", "BOLSA", "BOLSO", "BOMBA",
            "BRAGA", "BRASA", "BRAVO", "BRAZO", "BREVE", "BRUMA", "BRUXA", "BURRO", "CABAL", "CABRA", "CACAO", "CALDO", "CALMA", "CALVO", "CAMPO", "CANAL", "CANOA", "CARGA", "CARNE", "CARRO", "CARTA", "CASCO", "CASTO", "CAUSA",
            "CAUTO", "CAVAR", "CEGAR", "CENAR", "CERTO", "CESTA", "CICLO", "CIDRA", "CIFRA", "CINTA", "CIRCO", "CIVIL", "CLARO", "CLASE", "CLAVE", "CLIMA", "COCHE", "COLOR", "COMER", "CONTA", "COPIA", "CORPO", "CORTE", "COSER",
            "COSTA", "CREMA", "CRIAR", "CULPA", "CURSO", "CURTO", "DANZA", "DEBER", "DEDAL", "DENSO", "DENTE", "DIETA", "DIGNO", "DISCO", "DOLOR", "DOUTO", "DRAMA", "DUELO", "DUETO", "ERRAR", "ERROR", "ESTAR", "ETAPA", "FACER",
            "FALAR", "FALSO", "FALTA", "FAROL", "FATAL", "FEIRA", "FELIZ", "FERIR", "FEROZ", "FESTA", "FICAR", "FILME", "FINAL", "FLOCO", "FONTE", "FORMA", "FORNO", "FORTE", "FRACO", "FRESA", "FUMAR", "GOLPE", "GORDO", "GOZAR",
            "GRATO", "GRAVE", "GRUPO", "GUISO", "HONRA", "HORTA", "HOTEL", "HUMOR", "IGUAL", "LAGOA", "LARGO", "LAVAR", "LEGAR", "LETRA", "LEVAR", "LIBAR", "LIBRE", "LIBRO", "LICOR", "LINDO", "LISTA", "LISTO", "LITRO", "LOCAL",
            "LONGO", "LOUCO", "LUGAR", "LUNAR", "MACHO", "MADRE", "MAGRO", "MAIOR", "MANGA", "MANSO", "MARCA", "MAREA", "MATAR", "METAL", "METRO", "MIOLO", "MIRAR", "MOEDA", "MONTE", "MORAL", "MORAR", "MOSCA", "MOTOR", "MUDAR",
            "MUNDO", "MUSEO", "NACER", "NADAR", "NARIZ", "NEGAR", "NEGRO", "NIVEL", "NOBRE", "NOITE", "NORTE", "NOTAR", "OBTER", "OBVIO", "OLIVA", "OMBRO", "OPACO", "OPTAR", "OZONO", "PADRE", "PAGAR", "PALMA", "PANAL", "PAPEL",
            "PARAR", "PARTE", "PASAR", "PASTA", "PATIO", "PAUSA", "PECAR", "PEDIR", "PEDRA", "PEGAR", "PEITO", "PEIXE", "PERNA", "PESCA", "PIANO", "PISAR", "PISTA", "PIZZA", "PLANO", "PLUMA", "POBRE", "PODER", "POEMA", "POETA",
            "POLAR", "POMBO", "PONTE", "PORTA", "PORTO", "POSAR", "POSTO", "PRAIA", "PRATO", "PRAZA", "PRESO", "PRIMA", "PRIMO", "PROSA", "PULSO", "PUNTO", "RAPAZ", "REINO", "RESTO", "REZAR", "RITMO", "RODAR", "ROGAR", "ROUPA",
            "RUBIO", "RURAL", "SABER", "SACAR", "SALDO", "SALSA", "SALTO", "SANTO", "SECAR", "SELVA", "SENDA", "SERIO", "SERRA", "SINAL", "SITIO", "SOBRE", "SOPRO", "SORTE", "SUAVE", "SUMAR", "SUSTO", "SUTIL", "TAPAR", "TARDE",
            "TARDO", "TASCA", "TEMER", "TEMPO", "TENDA", "TENRO", "TENSO", "TENUE", "TERRA", "TEXTO", "TIGRE", "TINTA", "TIRAR", "TOCAR", "TOMAR", "TORRE", "TORTA", "TOTAL", "TRAER", "TRIGO", "TUMBA", "TURCO", "UNIDO", "USUAL",
            "VAPOR", "VASTO", "VEDAR", "VENTO", "VERDE", "VERSO", "VIGOR", "VISTA", "VIVAZ", "VIVIR", "VOCAL", "VOLTA", "VOTAR"
    };

    static void main() {
        String[] taboleiro = new String[MAX_INTENTOS];
        String palabraSecreta;
        int numIntentos = 0;

        palabraSecreta = escollerPalabra(dicionario);
        System.out.println("----> " + palabraSecreta);

        do {
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, false);
            taboleiro[numIntentos] = lerIntento(numIntentos);
            numIntentos++;
        } while (!xogoFinalizado(taboleiro, palabraSecreta, numIntentos));
    }

    /*
        Método que comproba se rematou o xogo ou non.
        Retorna true ou false e amosa unha mensaxe final.
     */
    private static boolean xogoFinalizado(String[] taboleiro, String palabraSecreta, int numIntentos) {
        if (palabraSecreta.equals(taboleiro[numIntentos - 1])) {
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, true);
            System.out.println("\nParabéns! Gañaches!");
            return true;
        } else if (numIntentos == MAX_INTENTOS) {
            mostrarTaboleiro(taboleiro, palabraSecreta, numIntentos, true);
            System.out.println("\nSentímolo! Perdiches!");
            return true;
        }
        return false;
    }


    /*
        Método que lee una palabra de 5 letras por tecladoy e a retorna en maiúsculas
     */
    private static String lerIntento(int numIntentos) {
        String intento;

        do {
            System.out.print("Intento " + (numIntentos + 1) + "? ");
            intento = sc.nextLine();
        } while (intento.length() != 5);

        return intento.toUpperCase();
    }

    /*
        Método que amosa o taboleiro en pantalla
     */
    private static void mostrarTaboleiro(String[] taboleiro, String palabraSecreta, int intentos, boolean xogoFinalizado) {
        System.out.println("\tADIVINA");
        System.out.println("LA PALABRA DEL DÍA");

        for (int i = 0; i < intentos; i++) {
            mostrarIntento(taboleiro[i], palabraSecreta);
        }

        if (!xogoFinalizado) {
            System.out.println("\t- - - - -");
        }
    }

    /*
        Método que amosa en pantalla un intento (palabra) introducido polo usuario
     */
    private static void mostrarIntento(String intento, String palabraSecreta) {
        String color;
        char letra;

        System.out.print("\t");
        for (int i = 0; i < intento.length(); i++) {
            letra = intento.charAt(i);
            color = calcularColor(palabraSecreta, intento, i);
            System.out.print(color + letra + " " + RESET);
        }
        System.out.println();
    }

    private static String calcularColor(String palabraSecreta, String intento, int posicion) {
        int contSecreta, contIntento;
        String letra = intento.substring(posicion, posicion + 1);

        if (palabraSecreta.substring(posicion, posicion + 1).equals(letra)) {
            return VERDE;
        } else if (!palabraSecreta.contains(letra)) {
            return RESET;
        } else {
            contSecreta = palabraSecreta.length() - palabraSecreta.replaceAll(letra, "").length();
            contIntento = intento.substring(posicion).length() - intento.substring(posicion).replaceAll(letra, "").length();
            if (contIntento <= contSecreta) {
                return AMARELO;
            }
        }
        return RESET;
    }

    /*
        Método que retorna unha palabra escollida ao chou do diccionario.
        Retorna a palabra convertida a maiúsculas.
     */
    private static String escollerPalabra(String[] dicionario) {
        Random random = new Random();
        int pos = random.nextInt(0, dicionario.length);
        return dicionario[pos].toUpperCase();
    }


}
