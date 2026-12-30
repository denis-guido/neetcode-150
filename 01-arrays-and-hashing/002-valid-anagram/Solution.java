import java.util.HashMap;
import java.util.Map;

class Solution {

    private Map<Character, Integer> countLetters(String text) {
        Map<Character, Integer> counts = new HashMap<>();

        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            int previous = counts.getOrDefault(letter, 0);
            counts.put(letter, previous + 1);
        }

        return counts;
    }

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        Map<Character, Integer> countS = countLetters(s);
        Map<Character, Integer> countT = countLetters(t);

        for (Map.Entry<Character, Integer> entry : countS.entrySet()) {
            char letter = entry.getKey();
            int timesInS = entry.getValue();
            int timesInT = countT.getOrDefault(letter, 0);

            if (timesInS != timesInT) {
                return false;
            }
        }

        return true;
    }
}
