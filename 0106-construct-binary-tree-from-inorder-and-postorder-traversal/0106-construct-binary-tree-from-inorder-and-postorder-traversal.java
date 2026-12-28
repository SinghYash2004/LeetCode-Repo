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
    int postIndex;

    public TreeNode maaKiAankh(int[] postorder, int inStart, int inEnd){
        if(inStart>inEnd) return null;

        TreeNode node = new TreeNode(postorder[postIndex--]);
        int rootIndex = map.get(node.val);

        node.right = maaKiAankh(postorder, rootIndex+1, inEnd);
        node.left = maaKiAankh(postorder, inStart, rootIndex-1);
        return node;
    }


    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i = 0; i<inorder.length; i++){
            map.put(inorder[i], i);
        }
        postIndex = postorder.length - 1; 
        return maaKiAankh(postorder, 0, inorder.length-1);
    }
}