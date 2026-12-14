import java.util.*;
public class SetMatrixZeroes{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int matrix[][]=new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        boolean firstRow=false;
        boolean firstCol=false;

        for(int j=0;j<cols;j++){
            if(matrix[0][j]==0){
                firstRow=true;
            }
        }
        for(int i=0;i<rows;i++){
            if(matrix[i][0]==0){
                firstCol=true;
            }
        }
        for(int i=1;i<rows;i++){
            for(int j=1;j<cols;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }
        for(int i=1;i<rows;i++){
            if(matrix[i][0]==0){
                for(int j=1;j<cols;j++){
                    matrix[i][j]=0;
                }
            }
        }
        for(int j=1;j<cols;j++){
            if(matrix[0][j]==0){
                for(int i=1;i<rows;i++){
                    matrix[i][j]=0;
                }
            }
        }
        if(firstRow){
            for(int j=0;j<cols;j++){
                matrix[0][j]=0;
            }
        }
        if(firstCol){
            for(int i=0;i<rows;i++){
                matrix[i][0]=0;
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}