package Task4;

public class Frequency {
    import java.util.LinkedHashMap;
import java.util.Map;

public static void printFrequencies(int[] arr) {
    Map<Integer, Integer> freq = new LinkedHashMap<>();
    for (int x : arr) {
        freq.put(x, freq.getOrDefault(x, 0) + 1);
    }
    for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
        System.out.println(entry.getKey() + ": " + entry.getValue());
    }
}
}
