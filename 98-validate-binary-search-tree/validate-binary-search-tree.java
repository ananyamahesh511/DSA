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
    boolean util(TreeNode node, long min, long max){
        if(node == null) return true;

        if(min >= node.val || max <= node.val) return false;

        return util(node.left, min, node.val) &&
               util(node.right, node.val, max);
    }

    public boolean isValidBST(TreeNode root) {
        TreeNode node = root;

        return util(node, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}