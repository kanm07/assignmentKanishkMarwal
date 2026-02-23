package com;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private Map<String, Double> it = new HashMap<>();
    private DiscountProvider ds;

    public Cart(DiscountProvider ds) {
        this.ds = ds;
    }

    public void add(String item, double p) {
        it.put(item, p);
    }

    public void remove(String item) {
        it.remove(item);
    }

    public double totalPrice() {
        double t = 0;
        for (double p : it.values()) {
            t += p;
        }

        double d = ds.getDiscountPercentage();

        return t - (t * d / 100);
    }
}