package Task2;

public class PivotIndex {
    public static int pivotIndex(int[] arr) {
    long totalSum = 0;
    for (int num : arr) {
        totalSum += num;
    }

    long leftSum = 0;
    for (int i = 0; i < arr.length; i++) {
        if (leftSum == totalSum - leftSum - arr[i]) {
            return i;
        }
        leftSum += arr[i];
    }
    return -1;
}
}
