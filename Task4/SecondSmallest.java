package Task4;

public class SecondSmallest {
    public static Integer secondSmallest(int[] arr) {
    Integer first = null, second = null;
    for (int x : arr) {
        if (first == null || x < first) {
            second = first;
            first = x;
        } else if (x != first && (second == null || x < second)) {
            second = x;
        }
    }
    return second;
}
}
