import java.util.Scanner;

public class banksystem {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);


        double balance = 50000;

        System.out.println("===== CHIMNEL BANK =====");
        System.out.println("1. Check balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("choose an option: ");

        int choice = input.nextInt();

        switch  (choice) {
            case 1:
                System.out.println("Your balance is N" + balance);
                break;
           
            case 2:
                System.out.println("Enter amount to deposit: ");
               
                double deposit = input.nextDouble();

                balance = balance + deposit;

            System.out.println("Depsoit successfull!");
            System.out.println("New balance: N" + balance);
            break;
            
            case 3:
                System.out.println("Enter amount to withdraw: ");
                double withdraw = input.nextDouble();

                    if (withdraw > 0){
                        if (withdraw <= balance) {
                            balance = balance - withdraw;
                            System.out.println("withdrawal successful!");
                            System.out.println("Remaining Balance: N" + balance);
                                
                        } else {
                            System.out.println("Insufficent funds.");
                    } } else {
                            System.out.println("Invalid Amount");
                        }
                        break;
            case 4: 
            System.out.println("Thank you for using Chimnel Bank.");
            break;

            default:
                System.out.println("Invalid options.");

                input.close();

            
        }
    }
}