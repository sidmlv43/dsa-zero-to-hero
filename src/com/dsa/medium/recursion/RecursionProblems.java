package com.dsa.medium.recursion;

public class RecursionProblems {
    public static void main(String[] args) {
        int x = 2, n = 8;
        System.out.println(pow(x, n));
    }

    public static double pow (double x, int n) {

        // x to the power 0 is always 1
        if (n == 0) {
            return 1;
        }

        // for negative
        if (n < 0) {
            return pow(1/x, -n);
        }


        // if exponent is even
        // example -> 2^8 = 4^4
        if (n % 2==0) {
            return pow(x * x, n / 2);
        }

        // example 2 ^ 9 -> 2 * 2 ^ 8 -> 2 * 4 ^ 4
        else {
            return x * pow(x * x, n / 2);
        }
    }
}
