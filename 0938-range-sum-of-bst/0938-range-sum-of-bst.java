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
    public int rangeSumBST(TreeNode root, int low, int high) {
        HashSet<TreeNode> set=new HashSet<>();
        int sum=0;
        Stack<TreeNode> s=new Stack<>();
        s.push(root);
        while(!s.isEmpty()){
            TreeNode node=s.pop();
            if(node.left!=null ) s.push(node.left);
            if(node.right!=null ) s.push(node.right);
            if(node.val>=low && node.val<=high){
                    sum+=node.val;

                    
                }
        }
        return sum;
    }
}