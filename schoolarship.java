import java.util.Scanner;
public class schoolarship {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        // use to read all input 

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your English score: ");
        int Englishscore = input.nextInt();

        System.out.print("Enter your Mathematics score: ");
        int Mathematicsscore = input.nextInt();

        System.out.print("Are you well behaved True/False: ");
        boolean wellbehaved = input.nextBoolean();

        if (Englishscore >= 70 && Mathematicsscore >= 70 && wellbehaved == true){
            System.out.println("Congratulations " + name + " You have been awarded schoolarship " );
        } else {
            System.out.println("Sorry " + name + " You do not qualify for the schoolarship" );
        }
        input.close();
    }
}
