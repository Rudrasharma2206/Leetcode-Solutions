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
    public int diameterOfBinaryTree(TreeNode root) {
        HashMap<TreeNode,Integer> map=new HashMap<>();
        Stack<TreeNode> s=new Stack<>();
        int diameter=0;
        s.push(root);
        while(!s.isEmpty()){
            TreeNode x=s.peek();
            if(x.left!=null && !map.containsKey(x.left)){
                s.push(x.left);
            }
            else if(x.right!=null && !map.containsKey(x.right)){
                s.push(x.right);
            }
            else{
                s.pop();
                int lh=map.getOrDefault(x.left,0);
                int rh=map.getOrDefault(x.right,0);
                map.put(x,1+Math.max(lh,rh));
                diameter=Math.max(diameter,lh+rh);
            }
        }
        return diameter;
    }
}