package com;

public class Account {

    private double bal;

    public Account(double initBal) {
        if (initBal < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.bal = initBal;
    }

    public void add(double amt) {
        if (amt <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        bal += amt;
    }

    public void remove(double amt) {
        if (amt <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (amt > bal) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        bal -= amt;
    }

    public double getBal() {
        return bal;
    }
}