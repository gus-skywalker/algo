package com.code.algo.Algorithms;

import java.util.ArrayList;
import java.util.List;

// Recursion and Backtracking
// (LeetCode #22) https://leetcode.com/problems/generate-parentheses/
public class GenerateParentheses {

/*  Time complexity is O(4^n/√n) (the nth Catalan number)

    Space complexity is O(n) for the recursion stack
*/
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, String current, int open, int close, int max) {
        // Base case: if the current string has max*2 characters
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }

        // If we can add more opening parentheses
        if (open < max) {
            backtrack(result, current + "(", open + 1, close, max);
        }

        // If we can add closing parentheses (must be less than opening)
        if (close < open) {
            backtrack(result, current + ")", open, close + 1, max);
        }
    }

    public static void main(String[] args) {
        GenerateParentheses generator = new GenerateParentheses();

        // Example 1
        System.out.println("n = 3:");
        System.out.println(generator.generateParenthesis(3));

        // Example 2
        System.out.println("\nn = 1:");
        System.out.println(generator.generateParenthesis(1));
    }

}
