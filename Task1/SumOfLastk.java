package Task1;

public class SumOfLastk {
    
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;

        int suffix[] = new int[n];

        suffix[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        int K = 3;

        if (K >= 1 && K <= n) {
            System.out.println(suffix[n - K]);
        }
    }
}

