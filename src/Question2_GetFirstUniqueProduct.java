package src;
import java.util.LinkedHashMap;
import java.util.Map;

public class Question2_GetFirstUniqueProduct {

    public static String getFirstUniqueProduct(String[] products) {
        if (products == null || products.length == 0) {
            return null;
        }

        // Keep track of the frequencies of the the product
        Map<String, Integer> freqMap = new LinkedHashMap<>();

        for (String product : products) {
            freqMap.put(product, freqMap.getOrDefault(product, 0) + 1);
        }

        // Return the first product with 1 count
        for (String product : products) {
            if (freqMap.get(product) == 1) {
                return product;
            }
        }
        return null;
    }
}