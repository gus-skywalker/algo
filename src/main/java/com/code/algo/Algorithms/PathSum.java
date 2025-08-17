package com.code.algo.Algorithms;

import java.util.ArrayList;
import java.util.List;


class BinaryTree {
    int value;
    BinaryTree left;
    BinaryTree right;

    BinaryTree(int value) {
        this.value = value;
    }
}

public class PathSum {

    public static List<List<Integer>> Solution(BinaryTree root, int sum) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        if (root != null) {
            dfs(root, new ArrayList<>(), 0, sum, res);
        }
        return res;
    }

    private static void dfs(BinaryTree node, List<Integer> currentPath, Integer currentSum, Integer expectedSum, List<List<Integer>> res) {
        if (node == null) return;
        BinaryTree nodeWithouLeaf = null;

        currentPath.add(node.value);
        currentSum += node.value;
        if (node.left == null && node.right == null) {
            nodeWithouLeaf = node;
        }

        if(nodeWithouLeaf != null && currentSum == expectedSum) {
            res.add(new ArrayList<>(currentPath)); // FAZ CÓPIA
        }

        dfs(node.left, currentPath, currentSum, expectedSum, res);
        dfs(node.right, currentPath, currentSum, expectedSum, res);

        currentPath.remove(currentPath.size() - 1);
    }

    public static void main(String[] args) {
        BinaryTree root = new BinaryTree(5);
        root.left = new BinaryTree(4);
        root.right = new BinaryTree(8);
        root.left.left = new BinaryTree(11);
        root.left.left.left = new BinaryTree(7);
        root.left.left.right = new BinaryTree(2);
        root.right.left = new BinaryTree(13);
        root.right.right = new BinaryTree(4);
        root.right.right.left = new BinaryTree(5);
        root.right.right.right = new BinaryTree(1);

        List<List<Integer>> result = PathSum.Solution(root, 22);
        System.out.println(result);
    }
}
