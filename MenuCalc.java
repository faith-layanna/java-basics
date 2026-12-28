package java_basics;
import java.util.Scanner;

public class MenuCalc {

    public static double getNumber(Scanner scan) {
        if (scan.hasNextDouble()) {
            return scan.nextDouble();
        }
        else {
            System.out.print("Please, enter a whole number: ");
            scan.next();
            return getNumber(scan);
        }
    }
    public static int getOption(Scanner scan) {
        if (scan.hasNextInt()) {
            int n = scan.nextInt();
            if (n < 0 || n > 4)
            {
                System.out.println("Unknown option.");
                System.out.print("Choose(0-4): ");
                scan.next();
                return getOption(scan);
            }
            return n;
        }
        else {
            System.out.println("Not a whole number.");
            scan.next();
            return getOption(scan);
        }
    }
    public static double add(double a, double b) {
        return a + b;
    }
    public static double subtract(double a, double b) {
        return a - b;
    }
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double divide(double a, double b) {
        return a / b;
    }
    public static void printResult(double x) {
        System.out.printf("%.2f\n", x);
    }
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int option;

        do {
            System.out.printf("    1) Add\n    2) Subtract\n    3) Multiply\n    4) Divide\n    0) Quit\n\nChoose(0 - 4): ");
            option = getOption(scan);
            if (option == 0) {
                System.out.println("Goodbye!");
                break;
            }
                
            System.out.printf("First number: ");
            double a = getNumber(scan);
            System.out.print("Second number: ");
            double b = getNumber(scan);
            switch (option) {
            case 1: 
                System.out.print(a + " + " + b + " = ");
                printResult(add(a, b));
                break;
            case 2:
                System.out.print(a + " - " + b + " = ");
                printResult(subtract(a, b));
                break;
            case 3:
                System.out.print(a + " * " + b + " = ");
                printResult(multiply(a, b));
                break;
            case 4:
                if (b == 0)
                    System.out.println("Cannot divide by zero.");
                else {
                    System.out.print(a + " / " + b + " = ");
                    printResult(divide(a, b));
                }   
                break;
            }
            System.out.println();
        } while (option != 0);
        

        scan.close();
    }
}
