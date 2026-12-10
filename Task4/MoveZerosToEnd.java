package Task4;

public class MoveZerosToEnd {
    public static void moveZerosToEnd(int[] arr) {
    int pos = 0;
    for (int x : arr) {
        if (x != 0) {
            arr[pos++] = x;
        }
    }
    while (pos < arr.length) {
        arr[pos++] = 0;
    }
}
}
