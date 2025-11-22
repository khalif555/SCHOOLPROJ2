import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorWithErrors {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            // Get first number
            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();

            // Get second number
            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();

            // Get operator
            System.out.print("Enter operator (+, -, *, /, %): ");
            char operator = input.next().charAt(0);

            double result;

            switch (operator) {

                case '+':
                    result = num1 + num2;
                    System.out.println("Result = " + result);
                    break;

                case '-':
                    result = num1 - num2;
                    System.out.println("Result = " + result);
                    break;

                case '*':
                    result = num1 * num2;
                    System.out.println("Result = " + result);
                    break;

                case '/':
                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero!");
                    } else {
                        result = num1 / num2;
                        System.out.println("Result = " + result);
                    }
                    break;

                case '%':
                    if (num2 == 0) {
                        System.out.println("Error: Cannot use modulus with zero!");
                    } else {
                        result = num1 % num2;
                        System.out.println("Result = " + result);
                    }
                    break;

                default:
                    System.out.println("Error: Invalid operator entered!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers only!");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }

        input.close();
    }
}
