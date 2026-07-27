public class resultchecker {
    public static void main(String[] args) {
        String studentName = "Daniel";
        int Mathematics = 78;
        int English = 90;
        int Chemistry = 55;
        int Physics = 78;
        int Biology = 67;
        int total = Mathematics + English + Chemistry + Physics + Biology;
        int average = total / 5;

        if (average >= 70) {
            System.out.println("Congratulations " + studentName + " You bagged Grade A you passed" );
        } else {
            if (average >= 60) {
                System.out.println("Congratulations " + studentName + " You bagged Grade B you passed" );
            } else {
                if (average >= 50) {
                    System.out.println("Congratulations " + studentName + " You bagged Grade C you passed" );
                } else {
                    if (average >= 45) {
                       System.out.println("Do better " + studentName + " You bagged Grade D you failed" );
                    } else {
                        System.out.println("Do better " + studentName + " You bagged Grade F you failed" );
                    }
                }
            }
        }

    }
}
