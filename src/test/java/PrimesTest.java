import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrimesTest {
    @Test
    void generatesFirstTenPrimes() {
        List<Integer> primes = new ArrayList<>();

        for (int prime : new PrimesGenerator(10))
            primes.add(prime);

        assertEquals(List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29), primes);
    }

    @Test
    void generateReturnsSameSequence() {
        assertEquals(List.of(2, 3, 5), new PrimesGenerator(3).generate());
    }
}
