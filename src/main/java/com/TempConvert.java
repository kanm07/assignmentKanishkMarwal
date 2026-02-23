package com;

public class TempConvert {

    public double cToF(double c) {
        return (c * 9 / 5) + 32;
    }

    public double fToC(double f) {
        return (f - 32) * 5 / 9;
    }
}