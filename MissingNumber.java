import java.util.*;
public class MissingNumber{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        int xor1=0;
        int xor2=0;
        for(int i=0;i<=n;i++){
            xor1^=i;
        }
        for(int i=0;i<n;i++){
            xor2^=arr[i];
        }
        System.out.print(xor1^xor2);
    }
}