package Task1;

public class UpdatePrefixSum {
    
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;

        // Update element
        int index = 2;
        int value = 10;

        arr[index] = value;

        // Rebuild prefix sum
        int prefix[] = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Range sum query
        int L = 1;
        int R = 3;

        int sum;

        if (L == 0) {
            sum = prefix[R];
        } else {
            sum = prefix[R] - prefix[L - 1];
        }

        System.out.println("Range sum: " + sum);
    }
}


