// Import Scanner to receive input from the user through the keyboard
import java.util.Scanner;

public class inputreturner {
    public static void main(String[] args) {

        // Create a Scanner object to receive keyboard inputNe
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        input.nextLine(); // Clears the leftover Enter key

        System.out.print("Enter your school: ");

        String school = input.nextLine();

        System.out.println("\n===== STUDENT INFORMATION =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("School: " + school);

        input.close();
    }
}