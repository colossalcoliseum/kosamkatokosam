import java.util.Scanner;

public class MatrixNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] input = scanner.nextLine().replace(",", " ").split(" ");
        int n = (int) Math.sqrt(input.length);
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = Integer.parseInt(input[i * n + j]);
            }
        }
        boolean[] flags = new boolean[n];
        for (int i = 0; i < n; i++) {
            resetFlags(flags);
            for (int j = 0; j < n; j++) {
                flags[matrix[i][j] - 1] = true;
            }
            if (!allNumbersPresent(flags)) {
                System.out.println("false");
                return;
            }
        }
        for (int i = 0; i < n; i++) {
            resetFlags(flags);
            for (int j = 0; j < n; j++) {
                flags[matrix[j][i] - 1] = true;
            }
            if (!allNumbersPresent(flags)) {
                System.out.println("false");
                return;
            }
        }
        System.out.println("true");

    }

    public static void resetFlags(boolean[] flags) {
        for (int i = 0; i < flags.length; i++) {
            flags[i] = false;
        }
    }

    public static boolean allNumbersPresent(boolean[] flags) {
        for (boolean flag : flags) {
            if (!flag) {
                return false;
            }
        }
        return true;
    }
}
