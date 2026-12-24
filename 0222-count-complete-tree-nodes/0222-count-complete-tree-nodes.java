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
    int leftMost(TreeNode root){
        if(root == null) return 0;
        return leftMost(root.left)+1;
    }

    int rightMost(TreeNode root){
        if(root == null) return 0;
        return rightMost(root.right)+1;
    }


    public int countNodes(TreeNode root) {
        if(root == null) return 0;

        int leftMostHeight = leftMost(root);
        int rightMostHeight = rightMost(root);

        if(leftMostHeight == rightMostHeight)
            return ((int)Math.pow(2, leftMostHeight) -1);
        
        return countNodes(root.left) + countNodes(root.right) + 1;
    }
}