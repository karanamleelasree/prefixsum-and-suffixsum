package Task4;

public class SecondLargest {
    public static Integer secondLargest(int[] arr) {
    Integer first = null, second = null;
    for (int x : arr) {
        if (first == null || x > first) {
            second = first;
            first = x;
        } else if (x != first && (second == null || x > second)) {
            second = x;
        }
    }
    return second;
}
}
