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
    int diff = Integer.MAX_VALUE;
    TreeNode prev = null;
    
    void findDiff(TreeNode root){
        if(root == null) return;

        findDiff(root.left);

        if(prev!=null){
            diff = Math.min(diff, Math.abs(root.val - prev.val));
        }

        prev = root;

        findDiff(root.right);
    }
    public int getMinimumDifference(TreeNode root) {
        diff = Integer.MAX_VALUE;
        prev = null;

        findDiff(root);
        return diff;
    }
}