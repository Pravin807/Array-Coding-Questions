import java.util.*;

public class sum2 {

    public static int[] findIndex(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];
            if (map.containsKey(diff)) {
                return new int[] { map.get(diff), i };
            }
            map.put(arr[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] arr = { 1, 8, 15, 2, 5 };
        int target = 13;

        System.out.println(Arrays.toString(findIndex(arr, target)));
    }
}