package com.code.algo.DataStructures;

import java.util.PriorityQueue;

// Heaps
// (LeetCode #215) https://leetcode.com/problems/kth-largest-element-in-an-array/description/
public class KthLargestElement {


/*    Método	Complexidade Tempo	Complexidade Espaço	Quando Usar
    Min-Heap	O(n log k)	O(k)	k pequeno
    Quickselect	O(n) caso médio	O(1)	k médio/grande
    Ordenação	O(n log n)	O(1) ou O(n)	Não recomendado*/


    //    Tempo: O(n log k) - Inserção/remoção no heap leva O(log k) e fazemos isso para n elementos
//
//    Espaço: O(k) - Armazenamos apenas k elementos no heap
    public static int findKthLargest(int[] nums, int k) {
        // Cria um min-heap com capacidade k
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            // Mantém o heap com tamanho k
            if (minHeap.size() > k) {
                minHeap.poll(); // Remove o menor elemento
            }
        }

        // A raiz do heap é o k-ésimo maior elemento
        return minHeap.peek();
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
