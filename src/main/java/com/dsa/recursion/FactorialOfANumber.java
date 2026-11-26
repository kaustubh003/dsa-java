package com.dsa.recursion;

public class FactorialOfANumber {

    public static int calculateFactorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        int fact_nn1 = calculateFactorial(n - 1);
        int fact_n = n * fact_nn1;
        return fact_n;
    }

    public static void main(String[] args) {
        int n = 5;
        int ans = calculateFactorial(5);
        System.out.println(ans);
    }
}
