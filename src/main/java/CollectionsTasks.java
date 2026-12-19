import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class CollectionsTasks {
    public static Integer[] createArray(int count) {
        Random random = new Random();
        Integer[] array = new Integer[count];

        for (int i = 0; i < count; i++)
            array[i] = random.nextInt(101);

        return array;
    }

    public static List<Integer> toList(Integer[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }

    public static void sortAscending(List<Integer> list) {
        Collections.sort(list);
    }

    public static void sortDescending(List<Integer> list) {
        Collections.sort(list);
        Collections.reverse(list);
    }

    public static void shuffle(List<Integer> list) {
        Collections.shuffle(list);
    }

    public static void shift(List<Integer> list) {
        Collections.rotate(list, 1);
    }

    public static List<Integer> unique(List<Integer> list) {
        List<Integer> result = new ArrayList<>(list);

        result.removeIf(number -> Collections.frequency(list, number) != 1);

        return result;
    }

    public static List<Integer> duplicates(List<Integer> list) {
        List<Integer> result = new ArrayList<>(list);

        result.removeIf(number -> Collections.frequency(list, number) == 1);

        return result;
    }

    public static Integer[] toArray(List<Integer> list) {
        return list.toArray(new Integer[0]);
    }

    public static Map<Integer, Integer> frequencies(List<Integer> list) {
        Map<Integer, Integer> result = new TreeMap<>();

        for (int number : list) {
            if (!result.containsKey(number))
                result.put(number, Collections.frequency(list, number));
        }

        return result;
    }
}
