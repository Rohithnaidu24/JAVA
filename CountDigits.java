import java.util.*;

public class CountDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int digits = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                digits++;
            }
        }

        System.out.println("No of digits = " + digits);
    }
}