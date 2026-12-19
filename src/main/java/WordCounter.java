import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public static Map<String, Integer> count(String text) {
        Map<String, Integer> result = new HashMap<>();
        String[] words = text.toLowerCase().split("[^a-z]+");

        for (String word : words) {
            if (word.isEmpty())
                continue;

            if (result.containsKey(word))
                result.put(word, result.get(word) + 1);
            else
                result.put(word, 1);
        }

        return result;
    }
}
