package com;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    void testInitBal() {
        Account acc = new Account(1000);
        assertEquals(1000, acc.getBal());
    }

    @Test
    void testAddIncreasesBal() {
        Account acc = new Account(500);
        acc.add(200);
        assertEquals(700, acc.getBal());
    }

    @Test
    void testAddNegativeThrows() {
        Account acc = new Account(500);
        assertThrows(IllegalArgumentException.class, () -> {
            acc.add(-100);
        });
    }

    @Test
    void testRemoveDecreasesBal() {
        Account acc = new Account(1000);
        acc.remove(300);
        assertEquals(700, acc.getBal());
    }

    @Test
    void testRemoveMoreThanBalThrows() {
        Account acc = new Account(500);
        assertThrows(IllegalArgumentException.class, () -> {
            acc.remove(600);
        });
    }
}