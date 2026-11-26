package com.dsa.recursion;

public class PowerOfX {

    public static int calcPower(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
        int xPowernm1 = calcPower(x, n - 1);
        return x * xPowernm1;
    }

    public static void main(String[] args) {
        int x = 2, n = 2;
        int ans = calcPower(x, n);
        System.out.println(ans);
    }
}
