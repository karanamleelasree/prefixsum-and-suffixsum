package Task2;

public class MaximumSuffixSum {
    public static long maxSuffixSum(int[] arr) {
    long currSum = 0;
    long maxSuffix = Long.MIN_VALUE;

    for (int i = arr.length - 1; i >= 0; i--) {
        currSum += arr[i];
        if (currSum > maxSuffix) {
            maxSuffix = currSum;
        }
    }
    return maxSuffix;
}
}
