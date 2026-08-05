import java.util.Scanner;

public class resturantorderingsystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== Daniel Resturant ======");
        System.out.println("1. Rice - N2500");
        System.out.println("2. Beans- N3500");
        System.out.println("3. Egusi - N4500");
        System.out.println("4. Eba- N2500");
        System.out.println("5. Exit");
        System.out.println("Choose an option");

        int select = input.nextInt();

        switch (select) {
            case 1:
                System.out.println("You ordered: Rice, Price = N2500");
                break;

            case 2:
                System.out.println("You ordered: Beans, Price = N3500");
                break;

            case 3:
                System.out.println("You ordered: Egusi, Price = N4500");
                break;

            case 4:
                System.out.println("You ordered: Eba, Price = N2500");
                break;

            case 5:
                System.out.println("Thanks for your patronage");
                break;
            default:
                System.out.println("Invalid option");
                break;
        }

        System.out.println("Would you like to order another item (Yes/no)");
        // String reorder = ;

    }
}