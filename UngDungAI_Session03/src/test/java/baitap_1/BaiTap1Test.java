package baitap_1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BaiTap1Test {

    private List<Double> prices;

    @BeforeEach
    public void setUp() {
        prices = new ArrayList<>();
    }

    @Test
    public void testCalculateSum() {
        prices.add(1200000.0);
        prices.add(850000.0);
        prices.add(1500000.0);
        prices.add(99000.0);
        prices.add(500000.0);
        prices.add(1200000.0);
        prices.add(75000.0);
        prices.add(850000.0);

        double sum = 0.0;
        for (double p : prices) sum += p;

        assertEquals(6274000.0, sum);
    }

    @Test
    public void testCalculateAverage() {
        prices.add(1200000.0);
        prices.add(850000.0);
        prices.add(1500000.0);
        prices.add(99000.0);
        prices.add(500000.0);
        prices.add(1200000.0);
        prices.add(75000.0);
        prices.add(850000.0);

        double sum = 0.0;
        for (double p : prices) sum += p;
        double avg = sum / prices.size();

        assertEquals(784250.0, avg);
    }

    @Test
    public void testCountGreaterThan1Million() {
        prices.add(1200000.0);
        prices.add(850000.0);
        prices.add(1500000.0);
        prices.add(99000.0);
        prices.add(500000.0);
        prices.add(1200000.0);
        prices.add(75000.0);
        prices.add(850000.0);

        int count = 0;
        for (double p : prices) {
            if (p > 1_000_000.0) count++;
        }

        assertEquals(3, count);
    }

    @Test
    public void testCountLessThan100k() {
        prices.add(1200000.0);
        prices.add(850000.0);
        prices.add(1500000.0);
        prices.add(99000.0);
        prices.add(500000.0);
        prices.add(1200000.0);
        prices.add(75000.0);
        prices.add(850000.0);

        int count = 0;
        for (double p : prices) {
            if (p < 100_000.0) count++;
        }

        assertEquals(2, count);
    }

    @Test
    public void testRemoveDuplicatesWithSet() {
        prices.add(1200000.0);
        prices.add(850000.0);
        prices.add(1500000.0);
        prices.add(99000.0);
        prices.add(500000.0);
        prices.add(1200000.0);
        prices.add(75000.0);
        prices.add(850000.0);

        Set<Double> unique = new HashSet<>(prices);

        assertEquals(6, unique.size());
    }

    @Test
    public void testEmptyPriceList() {
        double sum = 0.0;
        for (double p : prices) sum += p;

        assertEquals(0.0, sum);
        assertEquals(0, prices.size());
    }

    @Test
    public void testSinglePrice() {
        prices.add(500000.0);

        double sum = 0.0;
        for (double p : prices) sum += p;

        assertEquals(500000.0, sum);
        assertEquals(500000.0, sum / prices.size());
    }

    @Test
    public void testAllPricesGreaterThan1Million() {
        prices.add(1200000.0);
        prices.add(1500000.0);
        prices.add(2000000.0);

        int count = 0;
        for (double p : prices) {
            if (p > 1_000_000.0) count++;
        }

        assertEquals(3, count);
    }

    @Test
    public void testNoPricesGreaterThan1Million() {
        prices.add(500000.0);
        prices.add(850000.0);
        prices.add(900000.0);

        int count = 0;
        for (double p : prices) {
            if (p > 1_000_000.0) count++;
        }

        assertEquals(0, count);
    }

    @Test
    public void testBoundaryPrice() {
        prices.add(1_000_000.0);
        prices.add(100_000.0);

        int countGreater = 0;
        int countLess = 0;
        for (double p : prices) {
            if (p > 1_000_000.0) countGreater++;
            if (p < 100_000.0) countLess++;
        }

        assertEquals(0, countGreater);
        assertEquals(0, countLess);
    }
}

