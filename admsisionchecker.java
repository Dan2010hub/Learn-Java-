public class admsisionchecker {
    public static void main(String[] args) {
    
        String studentName = "Nelson daniel";
        int studentAge = 12;
        boolean English = false;
        boolean mathematics = false;
        boolean WAEC = false;

        if (studentAge <16) {
            System.out.println("Admission denied");
            if (WAEC == true) {
                System.out.println("Admission granted");

                if (mathematics == true) {
                    System.out.println("Admission granted");

                    if (English == true) {
                        System.out.println("Admission granted");
                    }else{
                        System.out.println("Admission denied you failed English");
                    }

                }else {
                    System.out.println("Admission denied you failed mathematics");
                }
            }else {
                System.out.println("update ur waec");
            }
       
        } else {
            System.out.println("Admission Granted");
        }
            
            
        
}
}
