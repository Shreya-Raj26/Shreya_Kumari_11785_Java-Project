import java.util.*;

class Calculator {

    // Method Overloading for Addition
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    double multiply(double a, double b) {
        return a * b;
    }

    // Division with Exception Handling
    double divide(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }
}

public class code {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("===== Scientific Calculator Professional =====");

        try {

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.println("\nChoose Operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Addition = " + calc.add(num1, num2));
                    break;

                case 2:
                    System.out.println("Subtraction = " + calc.subtract(num1, num2));
                    break;

                case 3:
                    System.out.println("Multiplication = " + calc.multiply(num1, num2));
                    break;

                case 4:
                    System.out.println("Division = " + calc.divide(num1, num2));
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } catch (ArithmeticException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Invalid Input! Please enter numbers only.");
        }

        sc.close();
    }
}