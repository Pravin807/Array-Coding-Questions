//using 2 pointer approach and return ans array

import java.util.*;

public class productArry {
    public static int[] product(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];

        int prefix = 1;
        int sufix = 1;
        // prefix
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix = arr[i] * prefix;
        }
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * sufix;
            sufix = sufix * arr[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        int[] result = product(arr);
        System.out.println(Arrays.toString(result));
        // product(arr);
    }
}
