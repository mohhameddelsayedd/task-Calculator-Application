import java.util.Scanner;

public class CalculatorApp {

    public static double add(double a, double b)
    {
        return a + b;
    }
    public static double subtract(double a, double b)
    {
        return a - b;
    }
    public static double multiply(double a, double b)
    {
        return a * b;
    }
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed!");
        }
        return a / b;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== Calculator Menu =====");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();


            if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }


            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();

            try {
                double result = 0;

                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        break;
                    case 4:
                        result = divide(num1, num2);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        continue;
                }

                System.out.println("Result = " + result);

            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

        } while (true);

        input.close();
    }
}


