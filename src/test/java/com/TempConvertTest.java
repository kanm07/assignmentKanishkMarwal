package com;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TempConvertTest {

    @Test
    void testCtoF() {
        TempConvert t = new TempConvert();
        assertEquals(32.0, t.cToF(0));
        assertEquals(212.0, t.cToF(100));
    }

    @Test
    void testFtoC() {
        TempConvert t = new TempConvert();
        assertEquals(0.0, t.fToC(32));
        assertEquals(100.0, t.fToC(212));
    }

    @Test
    void testNegC() {
        TempConvert t = new TempConvert();
        assertEquals(14.0, t.cToF(-10));
    }

    @Test
    void testLargeF() {
        TempConvert t = new TempConvert();
        assertEquals(537.7778, t.fToC(1000), 0.0001);
    }

    @Test
    void testZeroC() {
        TempConvert t = new TempConvert();
        assertEquals(32.0, t.cToF(0));
    }
}