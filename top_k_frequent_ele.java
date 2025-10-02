import java.util.*;

public class top_k_frequent_ele {
    public static int[] frequent(int[] arr, int k) {
        if (arr.length == k) {
            return arr;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(i, 0) + 1);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        // sort keyset
        Collections.sort(list, (a, b) -> map.get(b) - map.get(a));
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = list.get(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1, 2, 1, 2, 3, 1, 3, 2 };
        int k = 2;
        System.out.println(Arrays.toString(frequent(arr, k)));
    }
}
