package src;
import java.util.List;

public class Question1_GetLongestString {

    public static String getLongestString(List<Character> validChars, String[] strings) {
        String longest = "";

        // Loop through each string
        // For each string check whether it has valid chars
        // Keep track of the longest string found so far
        for (String s : strings) {
            if (isValid(s, validChars)) {
                if (s.length() > longest.length()) {
                    longest = s;
                }
            }
        }
        return longest;
    }

    private static boolean isValid(String s, List<Character> validChars) {
        // Check that s contains chars in validChars
        for (char c : s.toCharArray()) {
            if (!validChars.contains(c)) {
                return false;
            }
        }

        // Check that s does not contain consecutive chars
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                return false;
            }
        }

        return true;
    }
}