import java.util.*;
public class LongestSubarrayWithSumK{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        int k=sc.nextInt();
        int left=0;
        int right=0;
        int sum=arr[0];
        int maxLen=0;
        while(right<n){
            while(sum>k&&left<=right){
                sum-=arr[left];
                left++;
            }
            if(sum==k){
                maxLen=Math.max(maxLen,right-left+1);
            }
            if(right<n-1){
                right++;
                sum+=arr[right];
            }
            else{
                break;
            }
        }
        System.out.print(maxLen);
    }
}