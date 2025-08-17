package com.code.algo.DataStructures;

public class KthLargestElementQuickSelect {

//    Tempo: 	O(n) caso médio
//
//    Espaço: O(1)
    public static int findKthLargest(int[] nums, int k) {
        return quickselect(nums, 0, nums.length - 1, nums.length - k);
    }

    private static int quickselect(int[] nums, int left, int right, int k) {
        if (left == right) return nums[left];

        int pivotIndex = partition(nums, left, right);

        if (k == pivotIndex) {
            return nums[k];
        } else if (k < pivotIndex) {
            return quickselect(nums, left, pivotIndex - 1, k);
        } else {
            return quickselect(nums, pivotIndex + 1, right, k);
        }
    }

    private static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;

        for (int j = left; j < right; j++) {
            if (nums[j] < pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        swap(nums, i, right);
        return i;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        // Test cases
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        System.out.println("Kth largest (k=2): " + findKthLargest(nums1, 2)); // 5

        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println("Kth largest (k=4): " + findKthLargest(nums2, 4)); // 4

        // Edge case: k = 1 (maior elemento)
        int[] nums3 = {1, 2, 3, 4, 5};
        System.out.println("Kth largest (k=1): " + findKthLargest(nums3, 1)); // 5

        // Edge case: k = nums.length (menor elemento)
        System.out.println("Kth largest (k=5): " + findKthLargest(nums3, 5)); // 1
    }
}
