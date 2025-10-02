import java.util.*;

public class median_two_array {
    public static double median(int[] arr1, int[] arr2) {
        if (arr1.length > arr2.length) {
            return median(arr2, arr1);
        }
        int x = arr1.length;
        int y = arr2.length;

        int start = 0;
        int end = x;

        while (start <= end) {
            int partx = (start + end) / 2;
            int party = (x + y + 1) / 2 - partx;

            int xleft = (partx == 0) ? Integer.MIN_VALUE : arr1[partx - 1];
            int xright = (partx == x) ? Integer.MAX_VALUE : arr1[partx];

            int yleft = (party == 0) ? Integer.MIN_VALUE : arr2[party - 1];
            int yright = (party == y) ? Integer.MAX_VALUE : arr2[party];

            if (xleft <= yright && yleft <= xright) {
                if ((x + y) % 2 == 0) {
                    return (Math.max(xleft, yleft) + Math.min(xright, yright)) / 2.0;

                } else {
                    return Math.max(xleft, yleft);
                }
            } else if (xleft > yright) {
                end = partx - 1;
            } else {
                start = partx + 1;
            }

        }
        return 0;

    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2 };
        int[] nums2 = { 3, 4 };

        System.out.println(median(nums1, nums2));
    }
}
