package Task2;
//difference between prefix and suffix
public class Difference {
    public static int minDiffPrefixSuffix(int[] arr) {
    long totalSum = 0;
    for (int num : arr) {
        totalSum += num;
    }

    long leftSum = 0;
    long minDiff = Long.MAX_VALUE;
    int bestIdx = -1;

    for (int i = 0; i < arr.length; i++) {
        long rightSum = totalSum - leftSum - arr[i];
        long diff = Math.abs(leftSum - rightSum);
        if (diff < minDiff) {
            minDiff = diff;
            bestIdx = i;
        }
        leftSum += arr[i];
    }
    return bestIdx;
}
}
