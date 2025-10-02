import java.util.*;

public class find_all_duplicate_in_array {
    public static List<Integer> duplicate(int[] arr) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                result.add(arr[i]);
            } else {
                map.put(arr[i], 1);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 3, 2, 7, 8, 2, 3, 1 };
        System.out.println(duplicate(arr));
    }
}
