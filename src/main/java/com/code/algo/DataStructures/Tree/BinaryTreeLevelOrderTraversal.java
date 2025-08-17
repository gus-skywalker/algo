package com.code.algo.DataStructures.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {

// queue-based Breadth-First-Search
//    Time Complexity: O(n) - We visit each node exactly once
//
//    Space Complexity: O(n) - In the worst case, the queue could contain all leaf nodes (which is about n/2 nodes for a balanced tree)
//    O(w) onde w é a largura máxima da árvore
//    Melhor caso: w = 1 (árvore degenerada) → O(1)
//    Pior caso: w ≈ n/2 (árvore completa/balanceada) → O(n)
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = queue.poll();
                currentLevel.add(currentNode.val);

                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }

            result.add(currentLevel);
        }

        return result;
    }

    // DFS
    //    Time Complexity: O(n) - We visit each node exactly once
    //    Space Complexity:
    //    O(h) onde h é a altura da árvore
    //    Melhor caso (árvore balanceada): h = log n → O(log n)
    //    Pior caso (árvore degenerada/esquerda ou direita): h = n → O(n)
    public List<List<Integer>> levelOrderRecursive(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        helper(root, 0, result);
        return result;
    }

    private void helper(TreeNode node, int level, List<List<Integer>> result) {
        if (result.size() == level) {
            result.add(new ArrayList<>());
        }
        result.get(level).add(node.val);
        if (node.left != null) helper(node.left, level + 1, result);
        if (node.right != null) helper(node.right, level + 1, result);
    }

    public static void main(String[] args) {
        // Example 1
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20);
        root1.right.left = new TreeNode(15);
        root1.right.right = new TreeNode(7);

        BinaryTreeLevelOrderTraversal solution = new BinaryTreeLevelOrderTraversal();
        System.out.println(solution.levelOrder(root1)); // [[3], [9,20], [15,7]]

        // Example 2
        TreeNode root2 = new TreeNode(1);
        System.out.println(solution.levelOrder(root2)); // [[1]]

        // Example 3
        TreeNode root3 = null;
        System.out.println(solution.levelOrder(root3)); // []
    }
}
