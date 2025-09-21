package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import src.Question4_FindTopThreeWords;

public class Question4_FindTopThreeWordsTest {
    @Test
    void testExampleScenario() {
        String sentence = "hi there care to discuss algorithm basis or how to solve algorithm or";
        List<String> result = Question4_FindTopThreeWords.getTopThreeWords(sentence);
        assertEquals(List.of("algorithm", "or", "to"), result);
    }

    @Test
    void testLessThanThreeWords() {
        String sentence = "apple banana";
        List<String> result = Question4_FindTopThreeWords.getTopThreeWords(sentence);
        assertEquals(List.of("apple", "banana"), result);
    }

    @Test
    void testSameFrquencyWords() {
        String sentence = "dog cat bird dog cat duck duck";
        List<String> result = Question4_FindTopThreeWords.getTopThreeWords(sentence);
        assertEquals(List.of("cat", "dog", "duck"), result);
    }

    @Test
    void testEmptySentence() {
        String sentence = "";
        List<String> result = Question4_FindTopThreeWords.getTopThreeWords(sentence);
        assertEquals(List.of(), result);
    }
}
