package com.dsa.sorting;

public class SelectionSort {

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = {7, 8, 3, 1, 2};

        // time complexity = O (n^2)
        // selection sort
        for (int i = 0; i < nums.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[smallest] > nums[j])
                    smallest = j;
            }
            int temp = nums[smallest];
            nums[smallest] = nums[i];
            nums[i] = temp;
        }
        printArray(nums);
    }
}
