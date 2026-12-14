import java.util.*;
public class NextPermutation{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        int index=-1;
        
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                index=i;
                break;
            }
        }if(index==-1){
            int left=0;int right=arr.length-1;
            while(left<right){
                int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
            }
            
        }else{
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>arr[index]){
                int temp=arr[index];
                arr[index]=arr[i];
                arr[i]=temp;
                break;
            }
        }
        int left=index+1;
        int right=arr.length-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        }
        for(int i=0;i<arr.length;i++)System.out.print(arr[i]+" ");
        
    }
}