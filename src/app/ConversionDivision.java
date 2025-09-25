package app;

import java.util.Scanner;

public class ConversionDivision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer numero (double): ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo numero (double): ");
        double num2 = scanner.nextDouble();

        double divisionDecimal = num1 / num2;

        System.out.println("Division decimal: " + divisionDecimal);

        scanner.close();
    }
}
