import java.util.*;

public class subArraySum {
    public static int subArraytotal(int[] arr) {
        int current = 0;
        int maxValue = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (current < 0) {
                current = 0;
            }
            current += arr[i];
            maxValue = Math.max(current, maxValue);
        }
        return maxValue;
    }

    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println(subArraytotal(arr));
    }
}
