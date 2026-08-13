import java.util.Scanner;

public class caculatorswitch {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the 1st number: ");
        int number1 = keyboard.nextInt();

        System.out.print("Enter the 2nd number: ");
        int number2 = keyboard.nextInt();

        System.out.print("Enter the operator (+, -, *, /): ");
        // Consume the leftover newline from nextInt()
        keyboard.nextLine();
        String operator = keyboard.nextLine();

        int result = 0;
        boolean validOperation = true;

        switch (operator) {
            case "+":
                result = number1 + number2;
                break;
            case "-":
                result = number1 - number2;
                break;
            case "*":
                result = number1 * number2;
                break;
            case "/":
                // Prevent crash if dividing by zero
                if (number2 == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                    validOperation = false;
                } else {
                    result = number1 / number2;
                }
                break;
            default:
                System.out.println("The operator is invalid.");
                validOperation = false;
        }

        // Only print result if the operation succeeded
        if (validOperation) {
            System.out.println("The result is: " + result);
        }

        keyboard.close();
    }
}

