import java.util.*;
public class MergeIntervals {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int intervals[][]=new int[n][2];
		for(int i=0; i<n; i++) {
			intervals[i][0]=sc.nextInt();
			intervals[i][1]=sc.nextInt();
		}
		Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
		List<int[]>result=new ArrayList<>();
		for(int i=0; i<n; i++) {
			int[] current=intervals[i];

			if(result.isEmpty()) {
				result.add(current);
			} else {
				int[]last=result.get(result.size()-1);

				if(current[0]<=last[1]) {
					last[0]=Math.min(last[0],current[0]);
					last[1]=Math.max(last[1],current[1]);
				} else {
					result.add(current);
				}
			}
		}
		for(int[]interval : result){
		    System.out.println(Arrays.toString(interval));
		}
	}
}