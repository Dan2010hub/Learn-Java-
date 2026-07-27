public class nextedelse {
    public static void main(String[] args) {
        String studentName = "Nelson";
        int Mathematics = 56;
        int English = 56;
        int Chemistry = 99;
        int Physics = 98;
        int Biology = 56;
        int total = Mathematics + English + Physics + Chemistry + Biology;
        int average = total / 5;
        

        if (average >= 70) {
            System.out.println("Grade A");
        } else {
            if (average >= 60) {
                System.out.println("Grade B");
            } else {
                if (average >= 50) {
                    System.out.println("Grade C");
                } else {
                    if (average >= 45) {
                        System.out.println("Grade D");
                    } else {
                        System.out.println("Grade F");
                    }
                }
            }
        }

    }
}