package app;

import java.util.Scanner;

public class EntradaDatos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedir nombre
        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        // Pedir edad
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        // Mostrar resultados
        System.out.println("Nombre ingresado: " + nombre);
        System.out.println("Edad ingresada: " + edad);

        scanner.close();
    }
}