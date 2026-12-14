import java.util.*;
public class LeadersArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        ArrayList<Integer> leaders=new ArrayList<>();
        int maxRight=arr[arr.length-1];
        leaders.add(maxRight);
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]>maxRight){
                leaders.add(arr[i]);
                maxRight=arr[i];
            }
        }
        Collections.reverse(leaders);
        System.out.print(leaders+" ");

    }
}