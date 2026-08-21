import java.util.Scanner;
public class schoolsystem {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int result = 50;
        int attendance = 60; 
        String profile = " Passive Student";
        int choice = 0;
        do {
                System.out.println("===== SCHOOL PORTAL=====");
                System.out.println("1. Check Result");
                System.out.println("2. Check Attendance");
                System.out.println("3. Profile Status");
                System.out.println("4. Exit");

                System.out.println("Enter your choice: ");
                choice = keyboard.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Your result is " + result);
                        break;
                

                    case 2:
                        System.out.println("Your attendance is " + attendance);
                        break;

                    case 3:
                        System.out.println("Profile Status " + profile);
                        break;

                    case 4:
                        System.out.println("Goodbye !!");
                        break;
                   
                        default:
                             System.out.println("Invalid choice.");
                        break;
                }

   
        } while (choice !=4);


        keyboard.close();
    }
}
