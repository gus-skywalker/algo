package com.code.algo.Algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Sorting and Searching
// (LeetCode #56) https://leetcode.com/problems/merge-intervals/description/
public class MergeIntervals {

/*  Time Complexity:
    O(n log n) for sorting the intervals
    O(n) for the merging pass
    Overall: O(n log n)

    Space Complexity:
    O(n) for storing the result (in the worst case when no intervals merge)
*/

    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];
        merged.add(current);

        for (int[] interval : intervals) {
            int currentEnd = current[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];

            if (currentEnd >= nextStart) { // Overlapping intervals
                current[1] = Math.max(currentEnd, nextEnd);
            } else { // Non-overlapping interval
                current = interval;
                merged.add(current);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }

    public static void main(String[] args) {
        MergeIntervals merger = new MergeIntervals();

        // Example 1
        int[][] intervals1 = {{1,3},{2,6},{8,10},{15,18}};
        int[][] result1 = merger.merge(intervals1);
        System.out.println("Example 1:");
        printIntervals(result1);

        // Example 2
        int[][] intervals2 = {{1,4},{4,5}};
        int[][] result2 = merger.merge(intervals2);
        System.out.println("\nExample 2:");
        printIntervals(result2);
    }

    // Helper method to print intervals
    private static void printIntervals(int[][] intervals) {
        for (int[] interval : intervals) {
            System.out.print(Arrays.toString(interval) + " ");
        }
        System.out.println();
    }


}
