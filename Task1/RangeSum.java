package Task1;

public class RangeSum {
    
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;

        int prefix[] = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int queries[][] = {
            {1, 3},
            {0, 2},
            {2, 4}
        };

        for (int q = 0; q < queries.length; q++) {

            int L = queries[q][0];
            int R = queries[q][1];

            int sum;

            if (L == 0) {
                sum = prefix[R];
            } else {
                sum = prefix[R] - prefix[L - 1];
            }

            System.out.println(sum);
        }
    }
}


