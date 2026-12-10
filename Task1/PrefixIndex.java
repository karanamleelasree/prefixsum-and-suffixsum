package Task1;

public class PrefixIndex {
    
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;

        int prefix[] = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int K = 3;

        if (K >= 0 && K < n) {
            System.out.println(prefix[K]);
        }
    }
}


