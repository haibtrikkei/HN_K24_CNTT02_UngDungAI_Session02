package baitap_3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class BaiTap3Test {

    // Copy of isPrime from BaiTap3
    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    private List<Integer> getPrimesUpTo(int n) {
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        return primes;
    }

    @Test
    public void testIsPrimeBasic() {
        assertTrue(isPrime(2));
        assertTrue(isPrime(3));
        assertTrue(isPrime(5));
        assertTrue(isPrime(7));
    }

    @Test
    public void testIsPrimeNotPrime() {
        assertFalse(isPrime(0));
        assertFalse(isPrime(1));
        assertFalse(isPrime(4));
        assertFalse(isPrime(6));
        assertFalse(isPrime(8));
        assertFalse(isPrime(9));
    }

    @Test
    public void testIsPrimeLarge() {
        assertTrue(isPrime(97));
        assertTrue(isPrime(101));
        assertTrue(isPrime(997));
    }

    @Test
    public void testIsPrimeNotPrimeLarge() {
        assertFalse(isPrime(100));
        assertFalse(isPrime(102));
        assertFalse(isPrime(999));
    }

    @Test
    public void testPrimesUpTo10() {
        List<Integer> primes = getPrimesUpTo(10);
        assertEquals(4, primes.size());
        assertTrue(primes.contains(2));
        assertTrue(primes.contains(3));
        assertTrue(primes.contains(5));
        assertTrue(primes.contains(7));
    }

    @Test
    public void testPrimesUpTo20() {
        List<Integer> primes = getPrimesUpTo(20);
        assertEquals(8, primes.size());
    }

    @Test
    public void testPrimesUpTo100() {
        List<Integer> primes = getPrimesUpTo(100);
        assertEquals(25, primes.size());
    }

    @Test
    public void testPrimesUpTo1() {
        List<Integer> primes = getPrimesUpTo(1);
        assertEquals(0, primes.size());
    }

    @Test
    public void testPrimesUpTo2() {
        List<Integer> primes = getPrimesUpTo(2);
        assertEquals(1, primes.size());
        assertTrue(primes.contains(2));
    }

    @Test
    public void testPrimesAreInOrder() {
        List<Integer> primes = getPrimesUpTo(50);
        for (int i = 1; i < primes.size(); i++) {
            assertTrue(primes.get(i) > primes.get(i - 1));
        }
    }

    @Test
    public void testNoPrimesDuplicate() {
        List<Integer> primes = getPrimesUpTo(100);
        for (int i = 0; i < primes.size(); i++) {
            for (int j = i + 1; j < primes.size(); j++) {
                assertNotEquals(primes.get(i), primes.get(j));
            }
        }
    }

    @Test
    public void testSpecificPrimes() {
        List<Integer> primes = getPrimesUpTo(30);
        List<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(3);
        expected.add(5);
        expected.add(7);
        expected.add(11);
        expected.add(13);
        expected.add(17);
        expected.add(19);
        expected.add(23);
        expected.add(29);

        assertEquals(expected, primes);
    }

    @Test
    public void testPrimeLimitBoundary() {
        // 97 is prime, 98 is not, 99 is not, 100 is not, 101 is prime
        assertTrue(isPrime(97));
        assertFalse(isPrime(98));
        assertFalse(isPrime(99));
        assertFalse(isPrime(100));
        assertTrue(isPrime(101));
    }

    @Test
    public void testTwoPrimes() {
        assertTrue(isPrime(2));
        assertTrue(isPrime(3));
        assertFalse(isPrime(4));
    }
}

