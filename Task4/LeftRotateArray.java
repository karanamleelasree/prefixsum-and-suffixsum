package Task4;

public class LeftRotateArray {
    public static void leftRotateOne(int[] arr) {
    if (arr.length <= 1) return;
    int first = arr[0];
    for (int i = 1; i < arr.length; i++) {
        arr[i - 1] = arr[i];
    }
    arr[arr.length - 1] = first;
}
}
