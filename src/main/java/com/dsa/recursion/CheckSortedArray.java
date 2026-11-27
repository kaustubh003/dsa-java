package com.dsa.recursion;

public class CheckSortedArray {
    public static boolean checkSorted(int[] arr, int idx) {
        if (idx == arr.length - 1) {
            return true;
        }

        if (arr[idx] >= arr[idx + 1]) {
            return false;
        }
        return checkSorted(arr, idx + 1);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5};
        System.out.println(checkSorted(arr, 0));
    }
}
