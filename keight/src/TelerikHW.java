import java.util.Scanner;

public class TelerikHW {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int[][] matrix = new int[number][number];
        for (int i = 0; i < number; i++) {
            for (int j = 0; j < number; j++) {
                matrix[i][j] =j+1+i;
            }
        }
        for (int i = 0; i < number; i++) {
            for (int j = 0; j < number; j++) {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void aboveTheDiagonal() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        int rows = scanner.nextInt();
        int columns = scanner.nextInt();
        String[] numbers = input.split(",");

        if (numbers.length != rows * columns) {
            System.out.println("[]");
            return;
        }

        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = Integer.parseInt(numbers[i * columns + j]);
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("" + matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void testPrinter(int number) {

        String[] singles = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        String[] teens = {"", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        String[] tens = {"", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
        int tents = 0;
        int ones = 0;
        String numberS = Integer.toString(number);
        switch (numberS.length()) {
            case 1:
                if (number == 0) {
                    System.out.println("zero");
                } else {
                    System.out.println(singles[number]);
                }
                break;

            case 2:
                tents = Integer.parseInt(String.valueOf(numberS.charAt(0)));
                ones = Integer.parseInt(String.valueOf(numberS.charAt(1)));
                if (tents == 1) {
                    if (ones == 0) {
                        System.out.printf("%s", tens[tents]);
                    } else {
                        System.out.printf("%s", teens[ones]);
                        break;
                    }
                } else if (tents > 1) {
                    System.out.printf("%s %s", tens[tents], singles[ones]);
                }
                break;
            case 3:
                tents = Integer.parseInt(String.valueOf(numberS.charAt(1)));
                ones = Integer.parseInt(String.valueOf(numberS.charAt(2)));
                int huns = Integer.parseInt(String.valueOf(numberS.charAt(0)));
                if (tents == 1) {
                    if (ones == 0) {
                        System.out.printf("%s hundred and %s", singles[huns], tens[tents]);
                        break;
                    } else if (ones > 0) {
                        System.out.printf("%s hundred and %s", singles[huns], teens[ones]);
                        break;
                    }
                } else if (tents == 0) {
                    if (ones > 0) {
                        System.out.printf("%s hundred and %s", singles[huns], singles[ones]);
                        break;
                    }
                    if (ones == 0) {
                        System.out.printf("%s hundred ", singles[huns]);
                        break;
                    }
                } else if (ones == 0 && tents == 0) {
                    System.out.printf("%s hundred ", singles[huns]);
                    break;
                }
                System.out.printf("%s hundred and %s %s", singles[huns], tens[tents], singles[ones]);

                break;
        }
    }

    public static void deckFaces() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] cardFaces = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "K", "Q", "J",};
        boolean hasFaceBeenFound = false;
        for (int i = 0; i < cardFaces.length; i++) {
            if (cardFaces[i].equals(String.valueOf(input))) {
                hasFaceBeenFound = true;
                break;
            }
        }
        if (hasFaceBeenFound) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }

    public static void taxes() {
        Scanner scanner = new Scanner(System.in);
        int txtMsg = scanner.nextInt();
        int minutes = scanner.nextInt();
        double priceForAddidionalText = 0;
        double priceForAddionalCalls = 0;
        double additionalTaxesOwed = 0;
        double totalBill = 12;
        int additionalMessages = 0;
        int additionalCallsMinutes = 0;

        if (txtMsg > 20) {
            additionalMessages = txtMsg - 20;
            priceForAddidionalText = additionalMessages * 0.06;
            additionalTaxesOwed += priceForAddidionalText * 0.2;
        }
        System.out.printf("%d additional messages for %.2f levas\n", additionalMessages, priceForAddidionalText);
        if (minutes > 60) {
            additionalCallsMinutes = minutes - 60;
            priceForAddionalCalls = additionalCallsMinutes * 0.10;
            additionalTaxesOwed += priceForAddionalCalls * 0.2;
        }
        System.out.printf("%d additional minutes for %.2f levas\n", additionalCallsMinutes, priceForAddionalCalls);

        System.out.printf("%.2f additional taxes", additionalTaxesOwed);

        totalBill += additionalTaxesOwed + priceForAddidionalText + priceForAddionalCalls;
        System.out.printf("\n%.2f total bill", totalBill);
    }

    public static void biggestUsingIfStatements() {
        Scanner scanner = new Scanner(System.in);
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();
        double third = scanner.nextDouble();
        if (first == 0 || second == 0 || third == 0) {
            System.out.println("0");
        }
        if (first < 0) {//знам че мога и по-кратко; това е само една интерпретация на решение според условията :)
            if (second < 0) {
                if (third < 0) {
                    System.out.println("-");
                } else {
                    System.out.println("+");
                }
            } else if (second > 0) {
                if (third < 0) {
                    System.out.println("+");
                } else {
                    System.out.println("-");
                }
            }
        } else if (first > 0) {
            if (second < 0) {
                if (third < 0) {
                    System.out.println("+");
                } else {
                    System.out.println("-");
                }
            } else if (second > 0) {
                if (third < 0) {
                    System.out.println("-");
                } else {
                    System.out.println("+");
                }
            }
        }

    }

}
