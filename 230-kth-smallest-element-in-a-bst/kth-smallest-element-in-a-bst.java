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
    int cnt = 0;
    int res = 0;

    void util(TreeNode root, int k){
        if(root == null) return;

        util(root.left, k);

        cnt++;
        if(cnt == k){
            res = root.val;
            return;
        }

        util(root.right, k);
    }
    public int kthSmallest(TreeNode root, int k) {
        util(root, k);

        return res;
    }
}