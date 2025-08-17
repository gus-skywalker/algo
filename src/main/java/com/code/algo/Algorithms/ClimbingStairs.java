package com.code.algo.Algorithms;

/*
 Dynamic Programming
 (LeetCode #70) https://leetcode.com/problems/climbing-stairs/description/
*/
public class ClimbingStairs {

//    Complexidade de Tempo: O(n) - Percorremos a escada uma vez do degrau 3 até o degrau n.
//
//    Complexidade de Espaço: O(n) - Usamos um array de tamanho n+1 para armazenar os resultados intermediários.
    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // Versão otimizada em espaço
//    Complexidade de Tempo: O(n) - A mesma abordagem iterativa, mas com espaço constante.
//
//    Complexidade de Espaço: O(1) - Usamos apenas variáveis temporárias em vez de um array, reduzindo o espaço necessário.
    public static int climbStairsOptimized(int n) {
        if (n <= 2) {
            return n;
        }

        int prev1 = 1; // representa dp[i-1]
        int prev2 = 2;  // representa dp[i-2]

        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            prev1 = prev2;
            prev2 = current;
        }

        return prev2;
    }

    public static void main(String[] args) {
        // Testando a solução
        System.out.println("Ways to climb 1 stair: " + climbStairs(1)); // 1
        System.out.println("Ways to climb 2 stairs: " + climbStairs(2)); // 2
        System.out.println("Ways to climb 3 stairs: " + climbStairs(3)); // 3
        System.out.println("Ways to climb 5 stairs: " + climbStairs(5)); // 8
        System.out.println("Ways to climb 10 stairs: " + climbStairs(10)); // 89

        // Testando a versão otimizada
        System.out.println("\nOptimized version:");
        System.out.println("Ways to climb 5 stairs: " + climbStairsOptimized(5)); // 8
        System.out.println("Ways to climb 10 stairs: " + climbStairsOptimized(10)); // 89
    }

}
