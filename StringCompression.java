import java.util.*;
public class StringCompression {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        String s= sc.nextLine();
        char current=s.charAt(0);
        int count=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==current){
                count++;
            }else{
                System.out.print(current+""+count);
                current=s.charAt(i);
                count=1;
            }

        }System.out.print(current+""+count);
        
    }
}
