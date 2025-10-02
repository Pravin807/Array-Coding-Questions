
// valid anagram means the string contains the same laters in both the string
import java.util.*;

// using in build methods
public class valid_anagram {
    public static boolean checkAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        char[] a1 = a.toCharArray();
        char[] a2 = b.toCharArray();

        return Arrays.equals(a1, a2);

    }

    // withount in build method
    public static boolean anagram(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i) - 'a']++;
            count[b.charAt(i) - 'a']--;
        }
        for (int i = 0; i < a.length(); i++) {
            if (count[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String a = "pravin";
        String b = "pravin";
        System.out.println(checkAnagram(a, b));
        System.out.println(anagram(a, b));
    }
}
