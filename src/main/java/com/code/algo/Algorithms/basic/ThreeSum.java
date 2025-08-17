package com.code.algo.Algorithms.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {


    public static void main(String[] args) {
        int[] array = {12, 3, 1, 2, -6, 5, -8, 6};
        int target = 0;

        List<int[]> result = threeSumTwoPointers(array, target);
        if (!result.isEmpty()) {
            for (int[] trio : result) {
                System.out.println("Trio encontrado: " + Arrays.toString(trio));
            }
        } else {
            System.out.println("Nenhum trio encontrado que some " + target);
        }

    }

    // Time: BigO(n^3)
    // Space: BigO(1)
    private static List<int[]> threeSumCubed(int[] array, int target) {
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < array.length - 2; i++) {
            int first = array[i];
            for (int j = i + 1; j < array.length - 1; j++) {
                int second = array[j];
                for (int k = j + 1; k < array.length; k++) {
                    int third = array[k];
                    if (first + second + third == target) {
                        int[] group = new int[]{first, second, third};
                        Arrays.sort(group);
                        result.add(group);
                    }
                }
            }
        }
        return result;
    }

    private static List<int[]> threeSumTwoPointers(int[] array, int target) {
        List<int[]> result = new ArrayList<>();

        int[] sortedNumbers = array;
        Arrays.sort(sortedNumbers);

        // BigO(n^2)
        for (int current = 0; current < sortedNumbers.length; current++) {
            int leftPointer = current + 1;
            int rightPointer = sortedNumbers.length - 1;

            while(leftPointer < rightPointer) {
                int pointerSum = sortedNumbers[current];
                pointerSum += sortedNumbers[leftPointer];
                pointerSum += sortedNumbers[rightPointer];

                if(pointerSum < target) {
                    leftPointer += 1;
                } else if (pointerSum > target) {
                    rightPointer -= 1;
                } else {
                    int[] group = new int[]{sortedNumbers[current], sortedNumbers[leftPointer], sortedNumbers[rightPointer]};
                    Arrays.sort(group);
                    result.add(group);

                    // Done with 1st group, move forward
                    leftPointer += 1;
                    rightPointer += 1;

                }
            }
        }
        return result;
    }

}
