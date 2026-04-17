package task1;
import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Temperature Converter ---");
        System.out.print("Enter the temperature value: ");
        double value = input.nextDouble();

        System.out.print("Enter the original unit (C for Celsius, F for Fahrenheit, K for Kelvin): ");
        char unit = input.next().toUpperCase().charAt(0);

        convertTemperature(value, unit);

        input.close();
    }

    public static void convertTemperature(double val, char unit) {
        double c = 0, f = 0, k = 0;

        switch (unit) {
            case 'C':
                c = val;
                f = (val * 9/5) + 32;
                k = val + 273.15;
                break;
            case 'F':
                f = val;
                c = (val - 32) * 5/9;
                k = c + 273.15;
                break;
            case 'K':
                k = val;
                c = val - 273.15;
                f = (c * 9/5) + 32;
                break;
            default:
                System.out.println("Invalid unit entered.");
                return;
        }

        System.out.printf("\nResults:\n");
        System.out.printf("Celsius:    %.2f °C\n", c);
        System.out.printf("Fahrenheit: %.2f °F\n", f);
        System.out.printf("Kelvin:     %.2f K\n", k);
    }
}