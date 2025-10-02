import java.util.*;

public class containKey2 {

    public static boolean nearByDuplicate(int[] arr, int k) {
        int n = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (map.containsKey(arr[i])) {
                return true;
            } else {
                map.put(arr[i], i);
            }
            if (map.size() > k) {
                map.remove(arr[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 1, 2, 3 };
        int k = 2;
        System.out.println(nearByDuplicate(arr, k));
    }
}
