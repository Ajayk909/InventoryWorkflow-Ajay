import org.junit.Test;
import static org.junit.Assert.*;

public class NumberUtilitiesTest_Khunti {

    NumberUtilities util = new NumberUtilities();

    // Test for isPrime method
    @Test
    public void testIsPrime() {
        // Prime numbers
        assertTrue(util.isPrime(2));
        assertTrue(util.isPrime(7));
        assertTrue(util.isPrime(13));

        // Non-prime numbers
        assertFalse(util.isPrime(4));
        assertFalse(util.isPrime(9));

        // Edge cases
        assertFalse(util.isPrime(1));
        assertFalse(util.isPrime(0));
        assertFalse(util.isPrime(-5));
    }

    // Test for findMaximum method
    @Test
    public void testFindMaximum() {
        // Different arrangements
        assertEquals(10, util.findMaximum(10, 5, 3));
        assertEquals(20, util.findMaximum(5, 20, 3));
        assertEquals(30, util.findMaximum(5, 10, 30));

        // All equal
        assertEquals(7, util.findMaximum(7, 7, 7));

        // Negative numbers
        assertEquals(-1, util.findMaximum(-1, -5, -10));
    }
}