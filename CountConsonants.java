import java.util.*;

public class CountConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        s = s.toLowerCase();

        int consonants = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isLetter(ch) &&
                (ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u')) {
                consonants++;
            }
        }

        System.out.println("No of consonants = " + consonants);
    }
}