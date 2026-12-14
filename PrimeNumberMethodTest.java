/*
 * Class: CMSC201
 * Instructor: Grigoriy Grinberg
 * Description: junit tests for isPrime in PrimeNumberMethod
 * Due: 12/14/26
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Eloy Heredia-Guerrero
 */

import org.junit.Test;
import static org.junit.Assert.*;

/** tests isPrime in PrimeNumberMethod */
public class PrimeNumberMethodTest {

    /** tests isPrime with prime numbers */
    @Test
    public void testIsPrimeWithPrimes() {
        assertTrue(PrimeNumberMethod.isPrime(2));
        assertTrue(PrimeNumberMethod.isPrime(3));
        assertTrue(PrimeNumberMethod.isPrime(5));
        assertTrue(PrimeNumberMethod.isPrime(17));
    }

    /** tests isPrime with non-prime numbers */
    @Test
    public void testIsPrimeWithNonPrimes() {
        assertFalse(PrimeNumberMethod.isPrime(4));
        assertFalse(PrimeNumberMethod.isPrime(9));
        assertFalse(PrimeNumberMethod.isPrime(15));
    }
}