package Task4;

public class RightRotateArray {
    public static void rightRotateOne(int[] arr) {
    if (arr.length <= 1) return;
    int last = arr[arr.length - 1];
    for (int i = arr.length - 1; i > 0; i--) {
        arr[i] = arr[i - 1];
    }
    arr[0] = last;
}
}
