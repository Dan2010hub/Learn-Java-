public class loop2 {
    public static void main(String[] args) {
// seperating variables and consonatats
        String word = "Education";
        word = word.toLowerCase();
        
        int  total_vowel = 0;
       for  (int i = 0; i < word.length(); i ++) {
        char letter = word.charAt(i);

        if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
     
            System.out.println(letter  + " vowel");
        total_vowel ++;
            } else {
            System.out.println(letter +  " consonants");
        }
       }

        // for (int i = 0; i < word.length(); i++) {
        //     // 
        //     char letter = word.charAt(i);

        // if (letter == 'a' || letter == 'e' || letter == 'i' || letter == 'o' || letter == 'u') {
        //         System.out.println(letter  + " vowel");
        // } else {
        //     System.out.println(letter +  " consonants");
        // }
            
        }
      

    }

