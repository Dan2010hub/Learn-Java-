import java.util.Scanner;

public class schedule {

    // Beginning of main method - a program starts from this method and ends here
    public static void main(String[] args) {

        // TODO 2
        Scanner keyboard = new Scanner(System.in);

        // TODO 8
        int subChoice;

        // TODO 3
        int dayOfTheWeek = 1;

        // TODO 4
        System.out.println("********** MENU *****************");
        System.out.println("These are the choices for week of the day.");
        System.out.println("Please enter only values from 1-7:");
        System.out.println("1. MONDAY");
        System.out.println("2. TUESDAY");
        System.out.println("3. WEDNESDAY");
        System.out.println("4. THURSDAY");
        System.out.println("5. FRIDAY");
        System.out.println("6. SATURDAY");
        System.out.println("7. SUNDAY");
        System.out.println("***********************************");

        // TODO 5
        System.out.print("Enter your choice (1-7): ");
        dayOfTheWeek = keyboard.nextInt();

        // TODO 6
        switch (dayOfTheWeek) {

            case 1:
                System.out.println("Monday: It is back to work.....");

                // TODO 9
                System.out.println("\n*********** SUB MENU FOR MONDAY ******");
                System.out.println("1. Yes, I had my breakfast");
                System.out.println("2. No, I would like one");
                System.out.println("**************************************");

                // TODO 10
                System.out.print("Enter your choice: ");
                subChoice = keyboard.nextInt();

                // TODO 11
                if (subChoice == 1) {
                    System.out.println("Good. Now you have a catchup meeting at 9AM. Prepare your notes.");
                } else if (subChoice == 2) {
                    System.out.println("Lets us divert on Highway 54 and have a Burger on the drive in.");
                } else {
                    System.out.println("NO such choice available.");
                }
                break;

            case 2:
                System.out.println("1. Tuesday: Attend meeting .");
                System.out.println("2. Tuesday: Work from home .");

                subChoice = keyboard.nextInt();
                if (subChoice == 1) {
                    System.out.println("Good. Now you have a catchup meeting at 9AM. Prepare your notes.");
                } else if (subChoice == 2) {
                    System.out.println("Pick your laptop and start working.");
                } else {
                    System.out.println("NO such choice available.");
                }

                break;

            case 3:
                System.out.println("Wednesday: Attend team meeting.");
                break;

            case 4:
                System.out.println("Thursday: Continue with development tasks.");
                break;

            case 5:
                System.out.println("Friday: Finish pending work.");
                break;

            case 6:
                System.out.println("Saturday: Enjoy your weekend.");
                break;

            case 7:
                System.out.println("Sunday: Rest and prepare for the new week.");
                break;

            default:
                System.out.println("Invalid choice! Please enter a number between 1 and 7.");
        }

        keyboard.close();
    }
}