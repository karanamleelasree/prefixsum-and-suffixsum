package Task4;

public class RotateArrayByK {
    private static void reverse(int[] arr, int left, int right) {
    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
}

public static void rotateLeftK(int[] arr, int k) {
    int n = arr.length;
    if (n == 0) return;
    k = ((k % n) + n) % n; // handles k >= n and negative k
    if (k == 0) return;

    reverse(arr, 0, k - 1);
    reverse(arr, k, n - 1);
    reverse(arr, 0, n - 1);
}
}
