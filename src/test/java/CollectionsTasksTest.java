import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CollectionsTasksTest {
    @Test
    void createArrayFillsAllowedRange() {
        Integer[] array = CollectionsTasks.createArray(20);

        assertEquals(20, array.length);

        for (int number : array) {
            assertTrue(number >= 0 && number <= 100);
        }
    }

    @Test
    void sortAscendingPutsSmallestFirst() {
        List<Integer> list = new ArrayList<>(List.of(3, 1, 2));
        CollectionsTasks.sortAscending(list);

        assertEquals(List.of(1, 2, 3), list);
    }

    @Test
    void sortDescendingPutsLargestFirst() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        CollectionsTasks.sortDescending(list);

        assertEquals(List.of(3, 2, 1), list);
    }

    @Test
    void shufflePreservesSize() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        CollectionsTasks.shuffle(list);

        assertEquals(5, list.size());
    }

    @Test
    void shiftMovesLastElementToFront() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        CollectionsTasks.shift(list);

        assertEquals(List.of(5, 1, 2, 3, 4), list);
    }

    @Test
    void uniqueKeepsElementsOccurringOnce() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 2, 3, 3, 3, 4));

        assertEquals(List.of(1, 4), CollectionsTasks.unique(list));
    }

    @Test
    void duplicatesKeepRepeatedElements() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 2, 3, 3, 3, 4));

        assertEquals(List.of(2, 2, 3, 3, 3), CollectionsTasks.duplicates(list));
    }

    @Test
    void toArrayConvertsList() {
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
        Integer[] array = CollectionsTasks.toArray(list);

        assertEquals(3, array.length);
        assertEquals(10, array[0]);
        assertEquals(20, array[1]);
        assertEquals(30, array[2]);
    }

    @Test
    void frequenciesCountOccurrences() {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 2, 3));
        Map<Integer, Integer> frequencies = CollectionsTasks.frequencies(list);

        assertEquals(Map.of(1, 1, 2, 2, 3, 1), frequencies);
    }
}
