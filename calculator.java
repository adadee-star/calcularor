import java.util.Scanner;

public class calculator {

    // Method to add two numbers
    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    // Method to subtract two numbers
    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }

    // Method to multiply two numbers
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }

    // Method to divide two numbers
    public static double divide(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return num1 / num2;
    }

    // Method to calculate the power
    public static double power(double num1, double num2) {
        return Math.pow(num1, num2);
    }

    // Method to calculate the square root
    public static double squareRoot(double num) {
        if (num < 0) {
            System.out.println("Error: Cannot calculate square root of a negative number!");
            return 0;
        }
        return Math.sqrt(num);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;
        boolean continueCalculating = true;

        System.out.println("========================================");
        System.out.println("         Welcome to Java Calculator      ");
        System.out.println("========================================");
        System.out.println("\nOperations:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Power (^)");
        System.out.println("6. Square Root (√)");
        System.out.println("0. Exit");
        System.out.println("========================================\n");

        while (continueCalculating) {
            System.out.print("Enter an operation (0-6): ");
            int operation = scanner.nextInt();

            if (operation == 0) {
                System.out.println("Thank you for using the calculator. Goodbye!");
                continueCalculating = false;
                break;
            }

            if (operation == 6) {
                // Square root only needs one number
                System.out.print("Enter a number: ");
                double num = scanner.nextDouble();
                result = squareRoot(num);
                System.out.println("Result: √" + num + " = " + result + "\n");
            } else if (operation >= 1 && operation <= 5) {
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                switch (operation) {
                    case 1:
                        result = add(num1, num2);
                        System.out.println("Result: " + num1 + " + " + num2 + " = " + result + "\n");
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        System.out.println("Result: " + num1 + " - " + num2 + " = " + result + "\n");
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        System.out.println("Result: " + num1 + " * " + num2 + " = " + result + "\n");
                        break;
                    case 4:
                        result = divide(num1, num2);
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + result + "\n");
                        break;
                    case 5:
                        result = power(num1, num2);
                        System.out.println("Result: " + num1 + " ^ " + num2 + " = " + result + "\n");
                        break;
                }
            } else {
                System.out.println("Invalid operation! Please enter a number between 0 and 6.\n");
            }
        }

        scanner.close();
    }
}
