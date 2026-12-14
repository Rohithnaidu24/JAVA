import java.util.*;
public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++)arr[i]=sc.nextInt();

        if(arr.length==0){
            System.out.print(0);
            return;
        }
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        
        int maxCount=0;
        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i]-1)){
                int current=arr[i];
                int count =1;
                while(set.contains(current+1)){
                    current++;
                    count++;

                }
                maxCount=Math.max(maxCount,count);
            }
        }
        System.out.print(maxCount);

    }
}
