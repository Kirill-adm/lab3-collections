import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class PrimesGeneratorTest {
    public void print(int count) {
        PrimesGenerator generator = new PrimesGenerator(count);

        System.out.println("Простые числа (" + count + "):");
        Iterator<Integer> iterator = generator.iterator();

        while (iterator.hasNext())
            System.out.print(iterator.next() + " ");

        System.out.println();

        List<Integer> primes = generator.generate();
        Collections.reverse(primes);

        System.out.println("В обратном порядке:");
        iterator = primes.iterator();

        while (iterator.hasNext())
            System.out.print(iterator.next() + " ");

        System.out.println();
    }
}
