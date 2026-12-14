import java.util.*;
class Solution{
    void reverseArray(int []arr,int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public int[]rotateArray(int []arr,int k,String direction){
        int n=arr.length;

        if(n==0||k==0)return arr;
        k=k%n;

        if(direction.equals("right")){
            reverseArray(arr,0,n-1);
            reverseArray(arr,0,k-1);
            reverseArray(arr,k,n-1);

        }
        else if(direction.equals("left")){
            reverseArray(arr,0,k-1);
            reverseArray(arr,k,n-1);
            reverseArray(arr,0,n-1);
        }
        return arr;
    }
}


public class RotateArrayByKPlaces{
    public static void main(String[] args) {
        
    
    Solution sol=new Solution();
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int arr[]=new int[a];
    for(int i=0;i<arr.length;i++) arr[i]=sc.nextInt();
    sc.nextLine();
    String direction= sc.nextLine();
    int k=sc.nextInt();
    int []result=sol.rotateArray(arr,k,direction);
    for(int num:result){
        System.out.print(num+" ");
    }
    }
}
