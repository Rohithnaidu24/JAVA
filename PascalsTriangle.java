import java.util.*;
public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int rows=sc.nextInt();
        List<List<Integer>>result=new ArrayList<>();
        for(int i=0;i<rows;i++){
            List<Integer>row=new ArrayList<>();
            if(i==0){
                row.add(1);
            }
            else{
                row.add(1);
                List<Integer>previousRow=result.get(i-1);
                for(int j=1;j<previousRow.size();j++){
                    row.add(previousRow.get(j-1)+previousRow.get(j));
                }
                row.add(1);
            }
            result.add(row);
        }
        for(List<Integer>row:result){
            System.out.println(row);
        }
    }    
}
