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
    HashMap<Integer, Integer> map = new HashMap<>();
    int preStart = 0;

    private TreeNode helper(int[] preorder, int inStart, int inEnd) {
        if (inStart > inEnd)
            return null;

        TreeNode node = new TreeNode(preorder[preStart++]);

        int rootIndex = map.get(node.val);

        int leftSize = rootIndex - inStart;

        node.left = helper(preorder, inStart, rootIndex - 1);
        node.right = helper(preorder, rootIndex+1, inEnd);
        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i<inorder.length; i++){
            map.put(inorder[i], i);

        }
        return helper(preorder, 0, inorder.length - 1);
    }
}