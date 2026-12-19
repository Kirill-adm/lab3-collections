import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    private static void task1() {
        System.out.println("Задание 1. Коллекции");
        Integer[] array = CollectionsTasks.createArray(20);
        List<Integer> list = CollectionsTasks.toList(array);

        System.out.println("Массив:");
        System.out.println(Arrays.toString(array));
        System.out.println("Список:");
        System.out.println(list);

        CollectionsTasks.sortAscending(list);
        System.out.println("По возрастанию:");
        System.out.println(list);

        CollectionsTasks.sortDescending(list);
        System.out.println("По убыванию:");
        System.out.println(list);

        CollectionsTasks.shuffle(list);
        System.out.println("Перемешанный:");
        System.out.println(list);

        CollectionsTasks.shift(list);
        System.out.println("Сдвиг на 1:");
        System.out.println(list);

        System.out.println("Уникальные:");
        System.out.println(CollectionsTasks.unique(list));
        System.out.println("Дубликаты:");
        System.out.println(CollectionsTasks.duplicates(list));

        System.out.println("Массив из списка:");
        System.out.println(Arrays.toString(CollectionsTasks.toArray(list)));

        System.out.println("Частоты:");
        Map<Integer, Integer> frequencies = CollectionsTasks.frequencies(list);
        int inLine = 0;

        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue() + " ");
            inLine++;

            if (inLine == 8) {
                System.out.println();
                inLine = 0;
            }
        }

        System.out.println();
    }

    private static void task2() {
        System.out.println();
        System.out.println("Задание 2. Простые числа");
        PrimesGeneratorTest test = new PrimesGeneratorTest();

        test.print(10);
    }

    private static void task3() {
        System.out.println();
        System.out.println("Задание 3. Люди");
        List<Human> humans = new ArrayList<>();
        humans.add(new Human("Иван", "Иванов", 25));
        humans.add(new Human("Пётр", "Петров", 31));
        humans.add(new Human("Анна", "Смирнова", 19));
        humans.add(new Human("Олег", "Кузнецов", 42));
        humans.add(new Human("Мария", "Соколова", 27));

        System.out.println("HashSet:");
        System.out.println(new HashSet<>(humans));
        System.out.println("LinkedHashSet:");
        System.out.println(new LinkedHashSet<>(humans));
        System.out.println("TreeSet:");
        System.out.println(new TreeSet<>(humans));

        TreeSet<Human> byLastName = new TreeSet<>(new HumanComparatorByLastName());
        byLastName.addAll(humans);
        System.out.println("TreeSet с компаратором по фамилии:");
        System.out.println(byLastName);

        TreeSet<Human> byAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human first, Human second) {
                return Integer.compare(first.getAge(), second.getAge());
            }
        });
        byAge.addAll(humans);
        System.out.println("TreeSet с анонимным компаратором по возрасту:");
        System.out.println(byAge);
    }

    private static void task4() {
        System.out.println();
        System.out.println("Задание 4. Частоты слов");
        String text = "The quick brown fox jumps over the lazy dog. The dog wakes up and the fox runs away.";

        System.out.println(text);
        System.out.println(new TreeMap<>(WordCounter.count(text)));
    }

    private static void task5() {
        System.out.println();
        System.out.println("Задание 5. Обмен ключей и значений");
        Map<String, Integer> source = new HashMap<>();
        source.put("один", 1);
        source.put("два", 2);
        source.put("три", 3);

        System.out.println("Исходная:");
        System.out.println(source);
        System.out.println("Обмен:");
        System.out.println(MapUtils.swap(source));
    }
}
