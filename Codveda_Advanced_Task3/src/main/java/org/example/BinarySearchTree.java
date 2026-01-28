package org.example;


public class BinarySearchTree {

    private TreeNode root;

    public void insert(int value) {
        root = insertNode(root, value);
    }

    private TreeNode insertNode(TreeNode current, int value) {
        if (current == null) return new TreeNode(value);
        if (value < current.value) current.left = insertNode(current.left, value);
        else if (value > current.value) current.right = insertNode(current.right, value);
        return current;
    }

    public boolean search(int value) {
        return searchNode(root, value);
    }

    private boolean searchNode(TreeNode current, int value) {
        if (current == null) return false;
        if (value == current.value) return true;
        return value < current.value ? searchNode(current.left, value) : searchNode(current.right, value);
    }

    public void delete(int value) {
        root = deleteNode(root, value);
    }

    private TreeNode deleteNode(TreeNode current, int value) {
        if (current == null) return null;
        if (value < current.value) current.left = deleteNode(current.left, value);
        else if (value > current.value) current.right = deleteNode(current.right, value);
        else {
            if (current.left == null && current.right == null) return null;
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;
            int smallest = findSmallest(current.right);
            current.value = smallest;
            current.right = deleteNode(current.right, smallest);
        }
        return current;
    }

    private int findSmallest(TreeNode node) {
        return node.left == null ? node.value : findSmallest(node.left);
    }

    public String inOrder() {
        StringBuilder sb = new StringBuilder();
        inOrderTraversal(root, sb);
        return sb.toString();
    }

    private void inOrderTraversal(TreeNode node, StringBuilder sb) {
        if (node != null) {
            inOrderTraversal(node.left, sb);
            sb.append(node.value).append(" ");
            inOrderTraversal(node.right, sb);
        }
    }

    public String preOrder() {
        StringBuilder sb = new StringBuilder();
        preOrderTraversal(root, sb);
        return sb.toString();
    }

    private void preOrderTraversal(TreeNode node, StringBuilder sb) {
        if (node != null) {
            sb.append(node.value).append(" ");
            preOrderTraversal(node.left, sb);
            preOrderTraversal(node.right, sb);
        }
    }

    public String postOrder() {
        StringBuilder sb = new StringBuilder();
        postOrderTraversal(root, sb);
        return sb.toString();
    }

    private void postOrderTraversal(TreeNode node, StringBuilder sb) {
        if (node != null) {
            postOrderTraversal(node.left, sb);
            postOrderTraversal(node.right, sb);
            sb.append(node.value).append(" ");
        }
    }
}
