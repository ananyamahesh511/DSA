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
    boolean isLeaf(TreeNode root){
        if(root.left == null && root.right == null) return true;

        return false;
    }

    void util(TreeNode root){
        if(root == null || isLeaf(root)){
            return;
        }

        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        util(root.left);
        util(root.right);
    }
    
    public TreeNode invertTree(TreeNode root) {
        util(root);
        return root;
    }
}