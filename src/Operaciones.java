package app;

import java.util.Scanner;

public class Operaciones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = scanner.nextInt();

        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;

        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);

        if (num2 != 0) {
            int divisionEntera = num1 / num2;              // trunca decimales
            double divisionReal = (double) num1 / num2;    // con decimales
            int resto = num1 % num2;

            System.out.println("Division (entera): " + divisionEntera);
            System.out.println("Division (decimal): " + divisionReal);
            System.out.println("Resto: " + resto);
        } else {
            System.out.println("División: no se puede dividir por cero.");
        }

        scanner.close();
    }
}