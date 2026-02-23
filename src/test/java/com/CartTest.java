package com;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CartTest {

    @Mock
    DiscountProvider ds;

    @InjectMocks
    Cart c;

    @Test
    void tenPercent() {
        when(ds.getDiscountPercentage()).thenReturn(10.0);

        c.add("Book", 100);

        assertEquals(90.0, c.totalPrice(), 0.0001);
    }

    @Test
    void zeroPercent() {
        when(ds.getDiscountPercentage()).thenReturn(0.0);

        c.add("Pen", 50);

        assertEquals(50.0, c.totalPrice(), 0.0001);
    }

    @Test
    void fiftyPercent() {
        when(ds.getDiscountPercentage()).thenReturn(50.0);

        c.add("Shoes", 200);

        assertEquals(100.0, c.totalPrice(), 0.0001);
    }

    @Test
    void discountCalledOnce() {
        when(ds.getDiscountPercentage()).thenReturn(10.0);

        c.add("Bag", 100);
        c.totalPrice();

        verify(ds, times(1)).getDiscountPercentage();
    }

    @Test
    void multiItems() {
        when(ds.getDiscountPercentage()).thenReturn(20.0);

        c.add("Laptop", 1000);
        c.add("Mouse", 100);

        assertEquals(880.0, c.totalPrice(), 0.0001);
    }
}