package com.dsa.sorting;

public class InsertionSort {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = {7, 8, 3, 1, 2};

        // time complexity = O (n^2)
        // insertion sort
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            int j = i - 1;
            while (j >= 0 && current < nums[j]) {
                nums[j + 1] = nums[j];
                j--;
            }

            // placement
            nums[j + 1] = current;
        }


        printArray(nums);
    }
}
