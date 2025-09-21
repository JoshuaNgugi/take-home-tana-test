package tests;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import src.Question2_GetFirstUniqueProduct;

public class Question2_GetFirstUniqueProductTest {

    @Test
    void testExampleScenario() {
        String[] products = { "Apple", "Computer", "Apple", "Bag" };
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertEquals("Computer", result);
    }

    @Test
    void testAllRepeating() {
        String[] products = { "Pen", "Pen", "Book", "Book" };
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertNull(result);
    }

    @Test
    void testSingleElement() {
        String[] products = { "Laptop" };
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertEquals("Laptop", result);
    }

    @Test
    void testMultipleUniques() {
        String[] products = { "A", "B", "C", "A" };
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertEquals("B", result);
    }

    @Test
    void testEmptyArray() {
        String[] products = {};
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertNull(result);
    }

    @Test
    void testNullArray() {
        String[] products = null;
        String result = Question2_GetFirstUniqueProduct.getFirstUniqueProduct(products);
        assertNull(result);
    }
}
