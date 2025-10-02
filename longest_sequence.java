
// in these question we find the logest sequence which is present in the array like 1,2,3,4 then we return the 
//value like 4
import java.util.*;

public class longest_sequence {
    public static int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        HashSet<Integer> numSet = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            numSet.add(nums[i]);
        }
        int longestSum = 1;
        for (int num : numSet) {
            if (numSet.contains(num - 1)) {
                continue;
            } else {
                int currentNum = num;
                int currentsum = 1;
                while (numSet.contains(currentsum + 1)) {
                    currentNum++;
                    currentsum++;
                }
                longestSum = Math.max(currentsum, longestSum);
            }
        }
        return longestSum;
    }

    public static void main(String[] args) {
        int[] nums = { 100, 4, 200, 1, 3, 2 };
        System.out.println(longestConsecutive(nums));
    }
}
