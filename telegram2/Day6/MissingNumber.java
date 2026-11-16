package telegram2.Day6;

public class MissingNumber {
    public static void main(String[] args) {
        int[] seq = {1, 2, 4, 5};
        int n = seq.length + 1; // expected range is 1 to n
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int value : seq) {
            actualSum += value;
        }
        int missingNumber = expectedSum - actualSum;
        System.out.println("The missing number is = " + missingNumber);
    }
}
