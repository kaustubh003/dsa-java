package com.dsa.sorting;

public class BubbleSort {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = {7, 8, 3, 1, 2};

        // bubble sort
        // time complexity = O (n^2)
        for (int i = 0; i < nums.length - 1; i++) { // n - 1
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    // swap
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        printArray(nums);
    }
}
