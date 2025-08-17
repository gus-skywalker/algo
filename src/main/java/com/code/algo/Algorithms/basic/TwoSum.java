package com.code.algo.Algorithms.basic;

import java.util.*;

public class TwoSum {

    // Time Complexity: BigO(nˆ2)
    // Space Complexity: O(1)
    public static int[] twoSumSquare(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // Time Complexity: BigO(n)
    // Space Complexity: BigO(n)
    public static int[] twoSumHashTable(int[] nums, int target) {
        Map<Integer, Boolean> table = new HashMap<>();
        for (int n : nums) {
            int y = target - n;
            if (table.containsKey(y)) {
                return new int[]{y, n};
            } else {
                table.put(n, true);
            }
        }
        return new int[]{-1, -1};
    }

    // Time Complexity: BigO(n log(n))
    // Space Complexity: O(log n) - TimSort
    public static int[] twoSumTwoPointers(int[] nums, int target) {
        Arrays.sort(nums); // pre-requisite
        int left_pointer = 0;
        int right_pointer = nums.length -1;

        while(left_pointer < right_pointer) {
            int numbers_sum = nums[left_pointer] + nums[right_pointer];
            if (numbers_sum == target) {
                return new int[]{nums[left_pointer], nums[right_pointer]};
            } else if (numbers_sum < target) {
                left_pointer += 1;
            } else if (numbers_sum > target) {
                right_pointer -= 1;
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        int[] array = {4, 1, 2, -2, 11, 15, 1, -1, -6, -4};
        int target = 9;

//        int[] result = twoSumSquare(array, target);
//        if (result[0] != -1) {
//            System.out.println("Indices encontrados: " + result[0] + " e " + result[1]);
//            System.out.println("Valores: " + array[result[0]] + " + " + array[result[1]] + " = " + target);
//        } else {
//            System.out.println("Nenhum par encontrado que some " + target);
//        }

//        int[] result2 = twoSumHashTable(array, target);
//        if (result2.length > 0) {
//            System.out.println("Valores encontrados: " + result2[0] + " + " + result2[1] + " = " + target);
//        } else {
//            System.out.println("Nenhum par encontrado.");
//        }

        int[] result3 = twoSumTwoPointers(array, target);
        if (result3.length > 0) {
            System.out.println("Valores encontrados: " + result3[0] + " + " + result3[1] + " = " + target);
        } else {
            System.out.println("Nenhum par encontrado.");
        }
    }
}

