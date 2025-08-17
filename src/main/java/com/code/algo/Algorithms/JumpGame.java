package com.code.algo.Algorithms;

// Greedy Algorithms
// (LeetCode #55) https://leetcode.com/problems/jump-game/description/
public class JumpGame {

/*    Complexidade de Tempo: O(n) - Percorremos o array apenas uma vez.

    Complexidade de Espaço: O(1) - Usamos apenas um número constante de variáveis adicionais.
*/
public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            // Se o índice atual está além do máximo que podemos alcançar
            if (i > maxReach) return false;
            // Atualiza o alcance máximo
            maxReach = Math.max(maxReach, i + nums[i]); // o máximo entre seu valor atual e i + nums[i] (o mais longe que podemos ir a partir do índice atual).
            // Se já podemos alcançar o último índice
            if (maxReach >= nums.length - 1) return true;
        }
        return true;
    }

    public static void main(String[] args) {
        // Test cases
        int[] nums1 = {2, 3, 1, 1, 4};
        System.out.println(canJump(nums1)); // true

        int[] nums2 = {3, 2, 1, 0, 4};
        System.out.println(canJump(nums2)); // false

        int[] nums3 = {0};
        System.out.println(canJump(nums3)); // true

        int[] nums4 = {2, 0, 0};
        System.out.println(canJump(nums4)); // true

        int[] nums5 = {1, 1, 1, 0};
        System.out.println(canJump(nums5)); // true
    }

}
