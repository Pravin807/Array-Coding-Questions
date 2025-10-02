import java.util.*;

public class remove_Duplicate {
    public static int duplicate(int[] arr) {
        int index = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] != arr[i]) {
                arr[index] = arr[i];
                index++;
            }
        }
        // System.out.println(index);
        return index;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 2 };
        System.out.println(duplicate(arr));
    }
}
