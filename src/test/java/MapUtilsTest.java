import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MapUtilsTest {
    @Test
    void swapsKeysAndValues() {
        Map<String, Integer> source = new HashMap<>();
        source.put("a", 1);
        source.put("b", 2);

        assertEquals(Map.of(1, "a", 2, "b"), MapUtils.swap(source));
    }
}
