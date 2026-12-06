import java.util.Scanner;

public class ProgressReview {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] input = scanner.nextLine().split(",");
        int[] integerInput = new int[input.length];
         for (int i = 0; i < input.length; i++) {
            integerInput[i] = Integer.parseInt(input[i]);
        }
        int sum = sumOfFirstAndLast(integerInput);
        System.out.println(sum);
    }
    public static int sumOfFirstAndLast(int[] array){
        int first = array[0];
        int last = array[array.length-1];
        return first+last;
    }

}
