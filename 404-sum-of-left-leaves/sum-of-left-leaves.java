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
    int sum = 0;

    void util(TreeNode root, boolean isLchild){
        if(root == null) return;

        if(isLchild == true && (root.left == null &&  root.right == null)){
            sum += root.val;
        }

        util(root.left, true);
        util(root.right, false);
    }

    public int sumOfLeftLeaves(TreeNode root) {
        if(root.left == null && root.right == null)  return 0;

        util(root, false);

        return sum;
    }
}