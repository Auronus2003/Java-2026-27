package unidad1.Repaso;

import java.util.Locale;

public class Exercicio8 {

    static void main(String[] args) {
        String listaClientes = "juan garcía, 1234, juan@gmail.com;" + "María pérez, 5678, maria@gmail.com";

        String[][] tablaClientes;

        // Completar...
        System.out.println("Analizando lista de clientes...");
        String[] clientes = listaClientes.split(";");
        tablaClientes = new String[clientes.length][3];
        for (int i = 0; i < clientes.length; i++) {
            String[] datos = clientes[i].split(",");
            String[] palabras = datos[0].trim().toLowerCase().split("\\s+");
            String nome = "";
            for (int j = 1; j < palabras.length; j++) {
                nome += palabras[j].substring(0, 1).toUpperCase() + palabras[j].substring(1);
                if (j < palabras.length - 1) {
                    nome += " ";
                }
            }

            tablaClientes[i][0] = nome;
            tablaClientes[i][1] = datos[1].trim();
            tablaClientes[i][2] = datos[2].trim().toLowerCase();
        }
        System.out.println("Lista de clientes creada: ");
        System.out.println();
        for (int i = 0; i < tablaClientes.length; i++) {
            System.out.println("Nome: " + tablaClientes[i][0] + "  Identificador: " + tablaClientes[i][1] + "  Email:  " + tablaClientes[i][2]);
        }
    }
}
