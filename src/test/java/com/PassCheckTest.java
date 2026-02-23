package com;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PassCheckTest {

    @Test
    void testValid() {
        PassCheck p = new PassCheck();
        assertTrue(p.check("Strong@123"));
    }

    @Test
    void testShort() {
        PassCheck p = new PassCheck();
        assertFalse(p.check("S@1a"));
    }

    @Test
    void testNoUpper() {
        PassCheck p = new PassCheck();
        assertFalse(p.check("strong@123"));
    }

    @Test
    void testNoDigit() {
        PassCheck p = new PassCheck();
        assertFalse(p.check("Strong@Pass"));
    }

    @Test
    void testNoSpecial() {
        PassCheck p = new PassCheck();
        assertFalse(p.check("Strong1234"));
    }
}