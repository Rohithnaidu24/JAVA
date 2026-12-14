import java.util.*;
public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s= sc.nextLine();
        
        for(int i=0;i<s.length();i++){
            boolean found=false;
            for(int k=0;k<i;k++){
                if(s.charAt(i)==s.charAt(k)){
                    found =true;
                    break;
                }
            }
            if(!found){
                System.out.print(s.charAt(i));
            }
        }
    }
}
