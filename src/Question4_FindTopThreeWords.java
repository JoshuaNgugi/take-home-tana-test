package src;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Question4_FindTopThreeWords {
    public static List<String> getTopThreeWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return Collections.emptyList();
        }

        String[] words = sentence.trim().toLowerCase().split("\\s+");

        Map<String, Integer> freqMap = new HashMap<>();
        for (String word : words) {
            freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
        }

        // Sort by freq
        List<Map.Entry<String, Integer>> list = new ArrayList<>(freqMap.entrySet());
        list.sort((a, b) -> {
            if (!b.getValue().equals(a.getValue())) {
                return b.getValue() - a.getValue();
            } else {
                return a.getKey().compareTo(b.getKey());
            }
        });

        List<String> topThree = new ArrayList<>();
        for (int i = 0; i < Math.min(3, list.size()); i++) {
            topThree.add(list.get(i).getKey());
        }

        Collections.sort(topThree);
        return topThree;
    }
}
