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
    void solve(TreeNode root, int[] ans, StringBuilder sb) {
        sb.append(root.val);
        if (root.left == null && root.right == null) {
            ans[0] += Integer.parseInt(sb.toString());
        }
        if(root.left!=null) solve(root.left, ans, sb);
        if(root.right!=null) solve(root.right, ans, sb);

        sb.deleteCharAt(sb.length() - 1);
    }

    public int sumNumbers(TreeNode root) {
        int ans[] = {0};
        StringBuilder sb = new StringBuilder();
        solve(root, ans, sb);
        return ans[0];
    }
}