import java.util.*;

public class search_in_rotated_array {
    public static int searchInArray(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[left] <= arr[mid]) {
                if (target < arr[left] || target > arr[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            } else {
                if (target > arr[right] || target < arr[mid]) {
                    right = mid - 1;

                } else {
                    left = mid + 1;
                }
            }

        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 5, 6, 7, 0, 1, 2 };
        int target = 2;
        System.out.println(searchInArray(arr, target));
    }
}
