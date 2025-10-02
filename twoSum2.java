import java.util.*;

//solve using 2 pointer left and right
public class twoSum2 {
    public static int[] sum2(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            if (arr[left] + arr[right] > target) {
                right -= 1;
            } else if (arr[left] + arr[right] < target) {
                left += 1;
            } else {
                return new int[] { left + 1, right + 1 };
            }
        }
        return null;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 3, 4 };
        int target = 6;

        System.out.println((Arrays.toString(sum2(arr, target))));
    }
}
