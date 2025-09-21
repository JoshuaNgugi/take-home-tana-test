package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import src.Question1_GetLongestString;

public class Question1_GetLongestStringTest {

    @Test
    void testExample1() {
        List<Character> validChars = Arrays.asList('A', 'B', 'C', 'D');
        String[] strings = { "AABCDA", "ABCDZADC", "ABCDBCA", "ABCDABDCA" };

        String result = Question1_GetLongestString.getLongestString(validChars, strings);

        assertEquals("ABCDABDCA", result);
    }

    @Test
    void testNoValidStrings() {
        List<Character> validChars = Arrays.asList('A', 'B');
        String[] strings = { "CC", "DD", "EE" };

        String result = Question1_GetLongestString.getLongestString(validChars, strings);
        assertEquals("", result);
    }

    @Test
    void testMultipleSameLength() {
        List<Character> validChars = Arrays.asList('A', 'B', 'C');
        String[] strings = { "ABC", "BCA" };

        String result = Question1_GetLongestString.getLongestString(validChars, strings);

        assertEquals("ABC", result);
    }

    @Test
    void testConsecutiveRepeats() {
        List<Character> validChars = Arrays.asList('A', 'B', 'C');
        String[] strings = { "AABBCC", "ABCABC" };

        String result = Question1_GetLongestString.getLongestString(validChars, strings);

        assertEquals("ABCABC", result);
    }
}
