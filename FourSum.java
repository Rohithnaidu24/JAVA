import java.util.*;
public class FourSum
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		int[]arr=new int[n];
		for(int i=0;i<n;i++)arr[i]=sc.nextInt();
		Arrays.sort(arr);
		int target=sc.nextInt();
		List<List<Integer>>result=new ArrayList<>();
		for(int i=0;i<n;i++){
		    if(i>0 && arr[i]==arr[i-1]){
		        continue;
		    }
		    for(int j=i+1;j<n;j++){
		        if(j>i+1 && arr[j]==arr[j-1]){
		            continue;
		        }
		        int left=j+1;
		        int right=n-1;
		        while(left<right){
		            long sum = (long)arr[i] + arr[j] + arr[left] + arr[right];
		            if(sum<target){
		                left++;
		            }
		            else if(sum>target){
		                right--;
		            }else{
		                result.add(Arrays.asList(arr[i],arr[j],arr[left],arr[right]));
		                left++;
		                right--;
		                while(left<right &&arr[left]==arr[left-1]){
		                    left++;
		                }
		                while(left<right && arr[right]==arr[right+1]){
		                    right--;
		                }
		            }
		        }
		    }
		}
		for(List<Integer>ans:result)System.out.println(ans);
	}
}