import java.util.ArrayList;
import java.util.Scanner;

public class TeoplitzMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String matrixInput = scanner.nextLine();
        int columnCounter = 0;
        int rowCounter = 0;
        boolean areAllColumnsSameLength = true;

        ArrayList<Integer> lengthCheckerCounter = new ArrayList<>();
        ArrayList<Integer> elements = new ArrayList<>();
        String[] matrixRowsValues = matrixInput.split(",");
        for (int i = 0; i < matrixRowsValues.length; i++) {
            rowCounter++;
            String current = matrixRowsValues[i].replace(" ", "");
            int currentColumnCounter = 0;
            String [] strArray = current.split(" ");
            for (String str :strArray) {
                System.out.println(str + "<-");
                elements.add(Integer.parseInt(str));
                columnCounter++;
                currentColumnCounter++;
            }
            lengthCheckerCounter.add(currentColumnCounter);
        }

        for (int i = 0; i <elements.size() ; i++) {
            if (i==0)continue;
            if (!elements.get(i).equals(elements.get(i-1))){
                System.out.println("различен брой колони");
                break;
            }
        }
        int[] lengthCounterColumn = new int[columnCounter];
        int[][] fullMatrix = new int[rowCounter][columnCounter];
        int interCounter = 0;
   /*     for (int i = 0; i < rowCounter; i++) {
            for (int j = 0; j < columnCounter; j++) {
                fullMatrix[i][j] =
            }
        }*/
        System.out.println("rowCounter = " + rowCounter);
        System.out.println("columnCounter = " + columnCounter);


    }
}
/*
* int[][] exampleMatrix = {
                {1, 2, 3, 4},
                {5, 1, 2, 3},
                {9, 5, 1, 2},
        };
        int diff =1;// пример -> разликата между редове и колони + и -
        for (int i = 1; i <exampleMatrix.length ; i++) {
            for (int j = 0; j <exampleMatrix[i].length ; j++) {
                if (i==0||j==0)continue;

            }
        }*/