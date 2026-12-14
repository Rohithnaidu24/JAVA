import java.util.*;

public class RemoveSpaces {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String n = s.replace(" ", "");

        System.out.println(n);
    }
}