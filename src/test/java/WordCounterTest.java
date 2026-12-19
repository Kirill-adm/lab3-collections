import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WordCounterTest {
    @Test
    void countsIgnoringCase() {
        Map<String, Integer> result = WordCounter.count("Cat cat DOG dog cat");

        assertEquals(3, result.get("cat"));
        assertEquals(2, result.get("dog"));
    }

    @Test
    void emptyTextProducesEmptyMap() {
        Map<String, Integer> result = WordCounter.count("!@#");

        assertEquals(0, result.size());
    }
}
