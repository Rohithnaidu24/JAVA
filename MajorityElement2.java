import java.util.*;
public class MajorityElement2{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int candidate1=0;
        int candidate2=0;
        int count1=0;
        int count2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==candidate1){
                count1++;
            }
            else if(arr[i]==candidate2){
                count2++;
            }
            else if(count1==0){
                candidate1=arr[i];
                count1=1;
            }
            else if(count2==0){
                candidate2=arr[i];
                count2=1;
            }
            else{
                count1--;
                count2--;
            }
            
        }
        int freq1=0;
        int freq2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==candidate1){
                freq1++;
            }
            if(arr[i]==candidate2){
                freq2++;
            }
        }
        if(freq1>n/3)System.out.println(candidate1);
        if(freq2>n/3 && candidate2 != candidate1)System.out.println(candidate2);
    }
}