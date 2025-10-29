package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class StringCalculatorTest {

    @Test
    public void testEmptyString() {
        Main calc = new Main();
        assertEquals(0, calc.add("")); // Test for empty string
    }

    @Test
    public void testSingleNumber() {
        Main calc = new Main();
        assertEquals(5, calc.add("5")); // Test for single number
    }

    @Test
    public void testTwoNumbers() {
        Main calc = new Main();
        assertEquals(8, calc.add("3,5")); // Test for two numbers
    }

    @Test
    public void testMultipleNumbers() {
        Main calc = new Main();
        assertEquals(15, calc.add("1,2,3,4,5")); // Test for multiple numbers
    }

    @Test
    public void testNewLineDelimiter() {
        Main calc = new Main();
        assertEquals(6, calc.add("1,2,3")); // Test for newline as delimiter
    }

    @Test
    public void testCustomDelimiter() {
        Main calc = new Main();
        assertEquals(3, calc.add("//; 1;2")); // Test for custom delimiter
    }

    @Test
    public void testNegativeNumbers() {
        Main calc = new Main();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> calc.add("1,-2,3,-4"));
        assertEquals("negative numbers not allowed -2,-4", exception.getMessage()); // Test for negative numbers
    }
}
