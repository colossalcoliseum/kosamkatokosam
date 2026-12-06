public class Test {

    public static int sumDigits(String input) {
        int sum = 0;

        for (int i = 0; i < input.length(); i++) {
            char ca = input.charAt(i);
            if (Character.isDigit(ca)) {
                sum += Integer.parseInt(String.valueOf(ca));
            }
        }
        return sum;
    }

    public static int maxMerge(String firstNum, String secondNum) {
        char[] firstNumChar = firstNum.toCharArray();
        char[] secondNumChar = secondNum.toCharArray();
        char[] finalNum = new char[firstNum.length()];

        for (int i = 0; i < String.valueOf(firstNum).length(); i++) {
            if (firstNumChar[i] > secondNumChar[i]) {
                finalNum[i] = firstNumChar[i];
            }
            if (firstNumChar[i] < secondNumChar[i]) {
                finalNum[i] = secondNumChar[i];
            }
            if (firstNumChar[i] == secondNumChar[i]) {
                finalNum[i] = secondNumChar[i];
            }

        }
        System.out.println(finalNum);

        return 0;
    }

    public static int occurrences(char letter, String word) {
        int counter = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i)==letter){
                counter++;
            }
        }

        return counter;
    }
    public static char strongerLetter( String word, char letterOne, char letterTwo) {
        int counterLetterOne = 0;
        int counterLetterTwo = 0;
        int biggest = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i)==letterOne){
                counterLetterOne++;
            }
            if (word.charAt(i)==letterTwo){
                counterLetterTwo++;
            }
        }
        if (counterLetterOne>counterLetterTwo)return letterOne;
        if (counterLetterOne<counterLetterTwo)return letterTwo;
        if (counterLetterOne==counterLetterTwo)return letterOne;
        return 0;
    }
    public static boolean canFormTriangle(int one, int two, int three){
        return false;
    }

    public static void main(String[] args) {

        //System.out.println(sumDigits("abc1234"));
        //System.out.println(maxMerge("909", "190"));
        //System.out.println(occurrences('a', "aabba"));
        System.out.println(strongerLetter("aabbc", 'b', 'a'));
    }
}
