import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class PrimesGenerator implements Iterable<Integer> {
    private final int count;

    public PrimesGenerator(int count) {
        this.count = count;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int found;
            private int current = 1;

            @Override
            public boolean hasNext() {
                return found < count;
            }

            @Override
            public Integer next() {
                if (!hasNext())
                    throw new NoSuchElementException();

                while (!isPrime(++current)) {
                }

                found++;
                return current;
            }
        };
    }

    private static boolean isPrime(int number) {
        if (number < 2)
            return false;

        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0)
                return false;
        }

        return true;
    }

    public List<Integer> generate() {
        List<Integer> primes = new ArrayList<>();

        for (int prime : this)
            primes.add(prime);

        return primes;
    }
}
