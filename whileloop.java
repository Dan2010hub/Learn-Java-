public class whileloop {
    public static void main(String[] args) {
        
        int totalTrash = 22;
        int trashToCarry = 5;

        while (totalTrash > 0) {

            if ( totalTrash < 5) {
                trashToCarry = totalTrash;
            }
            totalTrash = totalTrash - trashToCarry;
            

            System.out.println("Removed 5 items. Total remaining: " + totalTrash);
        }


    }
}
