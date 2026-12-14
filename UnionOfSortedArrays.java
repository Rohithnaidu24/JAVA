import java.util.*;
public class UnionOfSortedArrays{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int n1[]=new int[n];
        for(int i=0;i<n;i++)n1[i]=sc.nextInt();
        int m=sc.nextInt();
        int n2[]=new int[m];
        for(int i=0;i<m;i++)n2[i]=sc.nextInt();
        ArrayList<Integer>ans=new ArrayList<>();
        int i=0,j=0;
        while(i<n1.length&&j<n2.length){
            if(n1[i]<n2[j]){
                if(ans.isEmpty()||ans.get(ans.size()-1)!=n1[i]){
                    ans.add(n1[i]);
                }
                i++;
            }
            else if(n1[i]>n2[j]){
                if(ans.isEmpty()||ans.get(ans.size()-1)!=n2[j]){
                    ans.add(n2[j]);
                }
                j++;
            }
            else{
                if(ans.isEmpty()||ans.get(ans.size()-1)!=n1[i]){
                    ans.add(n2[j]);
                }
                i++;j++;
                
            }
        }
        while(i<n1.length){
            
                if(ans.isEmpty()||ans.get(ans.size()-1)!=n1[i]){
                    ans.add(n1[i]);
                }
                i++;
            
        }
        while(j<n2.length){
             if(ans.isEmpty()||ans.get(ans.size()-1)!=n2[j]){
                    ans.add(n2[j]);
                }
                j++;
        }
        System.out.println(ans);
        
        
    }
}