package Task2;

public class LeftSumAndRightSum {
    public static void leftAndRightSum(int[] arr) {
    long totalSum = 0;
    for (int num : arr) {
        totalSum += num;
    }

    long leftSum = 0;
    for (int i = 0; i < arr.length; i++) {
        long rightSum = totalSum - leftSum - arr[i];
        System.out.println("Index " + i + ": Left = " + leftSum + ", Right = " + rightSum);
        leftSum += arr[i];
    }
}s
}
