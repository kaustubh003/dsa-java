package com.dsa.recursion;

public class CountTotalPathsInMaze {

    public static int countPaths(int n, int m, int i, int j) {
        if (i == n || j == m)
            return 0;

        if (i == n - 1 && j == m - 1)
            return 1;

        // move downwards
        int downPaths = countPaths(n, m, i + 1, j);

        // move right
        int rightPaths = countPaths(n, m, i, j + 1);

        return downPaths + rightPaths;
    }

    public static void main(String[] args) {
        int n = 3, m = 3;
        System.out.println(countPaths(n, m, 0, 0));
    }
}
