import java.util.*;

public class buyShellStock {
    public static int bestBuy(int[] arr) {
        int profit = 0;
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            profit = Math.max(profit, arr[i] - min);
        }
        return profit;
    }

    public static void main(String[] args) {
        int[] arr = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Best Profit is : " + bestBuy(arr));
    }
}
