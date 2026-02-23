package com;

public class PassCheck {

    public boolean check(String str) {

        if (str == null) {
            return false;
        }

        if (str.length() < 8) {
            return false;
        }

        boolean up = false;
        boolean dig = false;
        boolean sp = false;

        for (char c : str.toCharArray()) {

            if (Character.isUpperCase(c)) {
                up = true;
            } 
            else if (Character.isDigit(c)) {
                dig = true;
            } 
            else if (!Character.isLetterOrDigit(c)) {
                sp = true;
            }
        }

        return up && dig && sp;
    }
}