import java.util.*;

public class alian_Dictinary {
    public static boolean isAlienSorted(String[] words, String order) {

        Map<Character, Integer> orderMap = new HashMap<>();
        for (int i = 0; i < order.length(); i++) {
            orderMap.put(order.charAt(i), i);
        }
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = 0; j < words[i].length(); j++) {

                if (j >= words[i + 1].length()) {
                    return false;
                }
                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
                    int curr = orderMap.get(words[i].charAt(j));
                    int next = orderMap.get(words[i + 1].charAt(j));
                    if (next < curr) {
                        return false;
                    } else {
                        break;
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String[] words = { "word", "world", "row" };
        String order = "worldabcefghijkmnpqstuvxyz";

        System.out.println(isAlienSorted(words, order));

    }
}
