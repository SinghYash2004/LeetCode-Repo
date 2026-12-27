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
    public class pair{
        TreeNode node;
        long index;

        public pair(TreeNode node, long index){
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Queue<pair> queue = new LinkedList<>();
        queue.offer(new pair(root, 0));

        long maxWidth = 0;

        while(!queue.isEmpty()){
            int size = queue.size();
            long minIndex = queue.peek().index;
            long first = 0, last = 0;

            for(int i = 0; i<size; i++){
                pair p = queue.poll();

                TreeNode node = p.node;
                long index = p.index - minIndex;

                if(i == 0) first = index;
                if(i == size-1) last = index;

                if(node.left != null) queue.offer(new pair(node.left, 2*index));
                if(node.right != null) queue.offer(new pair(node.right, 2*index+1));
            }
            maxWidth = Math.max(maxWidth, last-first+1);
        }

        return (int) maxWidth;
    }
}