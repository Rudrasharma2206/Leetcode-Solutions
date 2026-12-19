/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode curr = root;
        TreeNode parent = null;

        // Step 1: Search for the node
        while(curr != null && curr.val != key) {
            parent = curr;

            if(key < curr.val)
                curr = curr.left;
            else
                curr = curr.right;
        }

        // Key not found
        if(curr == null) return root;

        // Step 2: Handle two children
        if(curr.left != null && curr.right != null) {
            TreeNode successor = curr.right;
            TreeNode successorParent = curr;

            while(successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            curr.val = successor.val;

            parent = successorParent;
            curr = successor;
        }

        // Step 3: Handle zero or one child
        TreeNode child;

        if(curr.left != null)
            child = curr.left;
        else
            child = curr.right;

        // Deleting the root node
        if(parent == null)
            return child;

        // Reconnect parent with child
        if(parent.left == curr)
            parent.left = child;
        else
            parent.right = child;

        return root;
    }
}