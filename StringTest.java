/*
 * Class: CMSC201
 * Instructor: Grigoriy Grinberg
 * Description: junit tests for string methods (length, charAt, substring, indexOf)
 * Due: 12/14/26
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Eloy Heredia-Guerrero
 */

import org.junit.Test;
import static org.junit.Assert.*;

/** tests basic string methods */
public class StringTest {

    /** tests length() */
    @Test
    public void testLength() {
        assertEquals(5, "Hello".length());
        assertEquals(0, "".length());
    }

    /** tests charAt() */
    @Test
    public void testCharAt() {
        String str = "Java";
        assertEquals('J', str.charAt(0));
        assertEquals('a', str.charAt(3));
    }

    /** tests substring() */
    @Test
    public void testSubstring() {
        String str = "Programming";
        assertEquals("gramming", str.substring(3));
        assertEquals("Prog", str.substring(0, 4));
    }

    /** tests indexOf() */
    @Test
    public void testIndexOf() {
        String str = "CMSC 201";
        assertEquals(0, str.indexOf('C'));
        assertEquals(5, str.indexOf("201"));
        assertEquals(-1, str.indexOf('Z'));
    }
}