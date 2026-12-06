import java.util.Scanner;

public class ProgressReviewPt2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3];
        int diff=0;
        int sumFirstLine =0;
        int sumLastLine =0;
        int result =1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = result*2;
                result*=2;
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i==0){
                    sumFirstLine+=matrix[i][j];
                }else if(i== matrix.length-1){
                    sumLastLine+=matrix[i][j];
                }
             }
         }
        diff = sumFirstLine-sumLastLine;
        System.out.println("diff = " + diff);
    }

}
