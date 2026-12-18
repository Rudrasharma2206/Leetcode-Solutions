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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();

        if(root == null) return list;
        q.offer(root);
        while(!q.isEmpty()){
            int n=q.size();

            ArrayList<Integer> inner=new ArrayList<>();
            for(int i=0;i<n;i++){
                if(q.peek().left!=null) q.offer(q.peek().left);
                if(q.peek().right!=null) q.offer(q.peek().right);
                inner.add(q.poll().val);
            }
            
            list.add(inner.get(n-1));
        }
        return list;
    }
}