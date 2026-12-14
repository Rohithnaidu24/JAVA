import java.util.*;
public class TwoSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        int target=sc.nextInt();
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int needed=target-arr[i];
            if(map.containsKey(needed)){
                System.out.println(map.get(needed)+" "+i);
            }
            map.put(arr[i],i);
        }
    }
}