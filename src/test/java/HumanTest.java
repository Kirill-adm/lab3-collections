import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class HumanTest {
    private final List<Human> humans = List.of(
            new Human("Иван", "Иванов", 25),
            new Human("Пётр", "Петров", 31),
            new Human("Анна", "Смирнова", 19));

    @Test
    void comparableComparesByLastName() {
        Human ivanov = new Human("Иван", "Иванов", 25);
        Human petrov = new Human("Пётр", "Петров", 31);

        assertEquals(-1, Integer.signum(ivanov.compareTo(petrov)));
        assertEquals(1, Integer.signum(petrov.compareTo(ivanov)));
    }

    @Test
    void hashSetKeepsAllElements() {
        assertEquals(3, new HashSet<>(humans).size());
    }

    @Test
    void equalsComparesAllFields() {
        Human first = new Human("Иван", "Иванов", 25);
        Human same = new Human("Иван", "Иванов", 25);
        Human other = new Human("Иван", "Иванов", 30);

        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, other);
    }

    @Test
    void linkedHashSetPreservesInsertionOrder() {
        assertEquals("[Иван Иванов, 25, Пётр Петров, 31, Анна Смирнова, 19]",
                new LinkedHashSet<>(humans).toString());
    }

    @Test
    void treeSetSortsByLastName() {
        assertEquals("[Иван Иванов, 25, Пётр Петров, 31, Анна Смирнова, 19]",
                new TreeSet<>(humans).toString());
    }

    @Test
    void treeSetWithComparatorSortsByLastName() {
        TreeSet<Human> set = new TreeSet<>(new HumanComparatorByLastName());
        set.addAll(humans);

        assertEquals("[Иван Иванов, 25, Пётр Петров, 31, Анна Смирнова, 19]", set.toString());
    }

    @Test
    void treeSetWithAnonymousComparatorSortsByAge() {
        TreeSet<Human> set = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human first, Human second) {
                return Integer.compare(first.getAge(), second.getAge());
            }
        });
        set.addAll(humans);

        assertEquals("[Анна Смирнова, 19, Иван Иванов, 25, Пётр Петров, 31]", set.toString());
    }
}
