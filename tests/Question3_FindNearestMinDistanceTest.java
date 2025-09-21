package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import src.Question3_FindNearestMinDistance;

public class Question3_FindNearestMinDistanceTest {

    @Test
    void testExampleScenario() {
        int[] arr = { 1, 2, 3, 1, 4, 5, 2 };
        int result = Question3_FindNearestMinDistance.findNearestMinDistance(arr);
        assertEquals(3, result);
    }

    @Test
    void testMultipleMinimums() {
        int[] arr = { 2, 1, 3, 1, 5, 1 };
        int result = Question3_FindNearestMinDistance.findNearestMinDistance(arr);
        assertEquals(2, result);
    }

    @Test
    void testAdjacentMinimums() {
        int[] arr = { 4, 2, 2, 5, 6 };
        int result = Question3_FindNearestMinDistance.findNearestMinDistance(arr);
        assertEquals(1, result);
    }

    @Test
    void testAllMinimums() {
        int[] arr = { 1, 1, 1, 1 };
        int result = Question3_FindNearestMinDistance.findNearestMinDistance(arr);
        assertEquals(1, result);
    }

    @Test
    void testInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question3_FindNearestMinDistance.findNearestMinDistance(null));
    }
}
