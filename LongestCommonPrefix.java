import java.util.*;
public class LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        if(n == 0){
    System.out.println("No Common Prefix");
    return;
}
        sc.nextLine();
        String[]arr=new String[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextLine();
        }
        String prefix=arr[0];
        for(int i=1;i<n;i++){
            while (!arr[i].startsWith(prefix)) {
                prefix = prefix.substring(0,prefix.length()-1);
                
            }
        }
       if(prefix.isEmpty()){
    System.out.println("No Common Prefix");
}
else{
    System.out.println(prefix);
}
    }
}
