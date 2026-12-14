import java.util.*;
public class ReArrangeBySign{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();

        int ans[]=new int[arr.length];
        int positiveIndex=0,negativeIndex=1;
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                ans[positiveIndex]=arr[i];
                positiveIndex=positiveIndex+2;
            }else{
                ans[negativeIndex]=arr[i];
                negativeIndex=negativeIndex+2;
            }
        }for(int i=0;i<n;i++)
        System.out.print(ans[i]+" ");
    }
}