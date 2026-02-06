package com.ontariotechu.sofe3980U;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class BinaryTest {

    @Test
    public void constructorValid() {
        Binary b = new Binary("1010");
        assertEquals("1010", b.getValue());
    }

    @Test
    public void constructorInvalid() {
        Binary b = new Binary("12A01");
        assertEquals("0", b.getValue());
    }

    @Test
    public void addTest() {
        Binary b1 = new Binary("101");
        Binary b2 = new Binary("10");
        Binary result = Binary.add(b1, b2);
        assertEquals("111", result.getValue());
    }

    @Test
    public void orTest() {
        assertEquals("111", Binary.orBinary("101", "010"));
    }

    @Test
    public void andTest() {
        assertEquals("0", Binary.andBinary("101", "010"));
    }

    // MULTIPLY TESTS (REQUIRED: AT LEAST 3)

    @Test
    public void multiplyTest1() {
        Binary b1 = new Binary("101");
        Binary b2 = new Binary("10");
        assertEquals("1010", Binary.multiply(b1, b2).getValue());
    }

    @Test
    public void multiplyTest2() {
        Binary b1 = new Binary("0");
        Binary b2 = new Binary("101");
        assertEquals("0", Binary.multiply(b1, b2).getValue());
    }

    @Test
    public void multiplyTest3() {
        Binary b1 = new Binary("1");
        Binary b2 = new Binary("111");
        assertEquals("111", Binary.multiply(b1, b2).getValue());
    }
}
