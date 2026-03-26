import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("==========================");
        System.out.println("     Basic Calculator     ");
        System.out.println("==========================");

        while (true) {

            System.out.println("\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("\nChoose an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("5")) {
                System.out.println("Goodbye!");
                break;
            }

            if (!choice.equals("1") && !choice.equals("2")
                    && !choice.equals("3") && !choice.equals("4")) {
                System.out.println("Invalid option. Please enter 1 to 5.");
                continue;
            }

            System.out.print("Enter first number: ");
            double num1 = readNumber(scanner);

            System.out.print("Enter second number: ");
            double num2 = readNumber(scanner);

            double result = 0;

            if (choice.equals("1")) {
                result = calc.add(num1, num2);
                System.out.println("Result: " + num1 + " + " + num2 + " = " + result);

            } else if (choice.equals("2")) {
                result = calc.subtract(num1, num2);
                System.out.println("Result: " + num1 + " - " + num2 + " = " + result);

            } else if (choice.equals("3")) {
                result = calc.multiply(num1, num2);
                System.out.println("Result: " + num1 + " * " + num2 + " = " + result);

            } else if (choice.equals("4")) {
                result = calc.divide(num1, num2);
                if (num2 != 0) {
                    System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                }
            }
        }

        scanner.close();
    }

    static double readNumber(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Not a valid number. Try again: ");
            }
        }
    }
}
