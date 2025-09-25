package app;

import java.util.Scanner;

public class ErrorScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // limpiar el buffer

        System.out.print("Ingresa tu ciudad: ");
        String ciudad = sc.nextLine();

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Ciudad: " + ciudad);

        sc.close();
    }
}