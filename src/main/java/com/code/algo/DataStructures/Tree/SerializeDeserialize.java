package com.code.algo.DataStructures.Tree;

public class SerializeDeserialize {

    // Serialize a binary tree to a string
    public String serialize(TreeNode root) {
        if (root == null) {
            return "null,";
        }
        return root.val + "," + serialize(root.left) + serialize(root.right);
    }

    // Deserialize a string to a binary tree
    public TreeNode deserialize(String data) {
        String[] nodes = data.split(",");
        return deserializeHelper(nodes, new int[]{0});
    }

    private TreeNode deserializeHelper(String[] nodes, int[] index) {
        if (index[0] >= nodes.length || nodes[index[0]].equals("null")) {
            index[0]++;
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(nodes[index[0]++]));
        node.left = deserializeHelper(nodes, index);
        node.right = deserializeHelper(nodes, index);
        return node;
    }

    public static void main(String[] args) {
        SerializeDeserialize sd = new SerializeDeserialize();

        // Example usage
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        String serialized = sd.serialize(root);
        System.out.println("Serialized: " + serialized);

        TreeNode deserializedRoot = sd.deserialize(serialized);
        String reserialized = sd.serialize(deserializedRoot);
        System.out.println("Reserialized: " + reserialized);
    }
}
