import java.util.*;
public class CountVowels{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s=sc.nextLine();
        int vowels =0;
        s=s.toLowerCase();
        for(int i=0;i<=s.length()-1;i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowels++;
            }
        }
        System.out.println("No of Vowels = "+vowels);

    }
}