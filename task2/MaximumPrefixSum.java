package Task2;

public class MaximumPrefixSum {
    public static long maxPrefixSum(int[] arr) {
    long currSum = 0;
    long maxPrefix = Long.MIN_VALUE;

    for (int num : arr) {
        currSum += num;
        if (currSum > maxPrefix) {
            maxPrefix = currSum;
        }
    }
    return maxPrefix;
}
}
