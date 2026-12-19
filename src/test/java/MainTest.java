import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    @Test
    void mainDemonstratesAllTasks() {
        ConsoleOutput output = new ConsoleOutput();

        output.start();
        Main.main(new String[0]);
        String text = output.stop();

        assertTrue(text.contains("Задание 1. Коллекции"));
        assertTrue(text.contains("Задание 2. Простые числа"));
        assertTrue(text.contains("Задание 3. Люди"));
        assertTrue(text.contains("Задание 4. Частоты слов"));
        assertTrue(text.contains("Задание 5. Обмен ключей и значений"));
        assertTrue(text.contains("Массив:"));
        assertTrue(text.contains("По возрастанию:"));
        assertTrue(text.contains("По убыванию:"));
        assertTrue(text.contains("Перемешанный:"));
        assertTrue(text.contains("Сдвиг на 1:"));
        assertTrue(text.contains("Уникальные:"));
        assertTrue(text.contains("Дубликаты:"));
        assertTrue(text.contains("Массив из списка:"));
        assertTrue(text.contains("Частоты:"));
        assertTrue(text.contains("2 3 5 7 11 13 17 19 23 29"));
        assertTrue(text.contains("29 23 19 17 13 11 7 5 3 2"));
        assertTrue(text.contains("HashSet:"));
        assertTrue(text.contains("LinkedHashSet:"));
        assertTrue(text.contains("TreeSet:"));
        assertTrue(text.contains("TreeSet с компаратором по фамилии:"));
        assertTrue(text.contains("TreeSet с анонимным компаратором по возрасту:"));
        assertTrue(text.contains("the=4"));
        assertTrue(text.contains("quick=2"));
        assertTrue(text.contains("Исходная:"));
        assertTrue(text.contains("Обмен:"));
        assertTrue(text.contains("1=один"));
    }
}
