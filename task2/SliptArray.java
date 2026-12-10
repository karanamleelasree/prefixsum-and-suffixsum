package Task2;

public class SliptArray {
    public static boolean canSplitEqualSum(int[] arr) {
    long totalSum = 0;
    for (int num : arr) {
        totalSum += num;
    }

    if (totalSum % 2 != 0) {
        return false;
    }

    long target = totalSum / 2;
    long prefixSum = 0;

    // Stop at arr.length - 1 so the right subarray stays non-empty
    for (int i = 0; i < arr.length - 1; i++) {
        prefixSum += arr[i];
        if (prefixSum == target) {
            return true;
        }
    }
    return false;
}
}
