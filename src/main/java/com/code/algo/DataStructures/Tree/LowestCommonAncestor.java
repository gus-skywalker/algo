package com.code.algo.DataStructures.Tree;

public class LowestCommonAncestor {

//    Tempo: O(n) no pior caso, onde n é o número de nós (precisa visitar todos).
//    Espaço: O(h) devido à pilha de recursão, onde h é a altura da árvore.
//    Balanceada → O(log n)
//    Desbalanceada → O(n)
    public TreeNode genericBSTRecursive(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = genericBSTRecursive(root.left, p, q);
        TreeNode right = genericBSTRecursive(root.right, p, q);

        if (left != null && right != null) {
            return root; // p and q found in different subtrees
        }
        return left != null ? left : right; // Either one of them is found
    }


//    Time complexity: O(h) where h is the height of the BST (O(log n) if balanced).
//    Space complexity: O(1) since we use an iterative approach.
    public TreeNode lowestCommonAncestorIterative(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;

        while (root != null) {
            if (root.val > p.val && root.val > q.val) {
                root = root.left;
            } else if (root.val < p.val && root.val < q.val ) {
                root = root.right;
            } else {
                return root; // This is the LCA
            }
        }
        return null; // This should never happen if p and q are guaranteed to be in the tree
    }

    public static void main(String[] args) {
        // Building tree [6,2,8,0,4,7,9,null,null,3,5]
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        TreeNode p = root.left;  // Node 2
        TreeNode q = root.right; // Node 8

        LowestCommonAncestor sol = new LowestCommonAncestor();
        TreeNode lca = sol.lowestCommonAncestorIterative(root, p, q);

        System.out.println("LCA: " + lca.val); // Output: 6
    }

}
