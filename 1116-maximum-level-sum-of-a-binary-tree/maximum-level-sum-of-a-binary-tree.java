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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        int level = 0;
        int maxi = Integer.MIN_VALUE;
        int res = 0;

        if(root != null){
            q.add(root);
        }

        while(!q.isEmpty()){
            level++;
            int size = q.size();
            int sum = 0;

            for(int i=0; i<size; i++){
                TreeNode node = q.remove();
                sum += node.val;

                if(node.left != null) q.add(node.left);
                if(node.right != null) q.add(node.right);
            }

            if(sum > maxi){
                maxi = sum;
                res = level;
            }
        }

        return res;
    }
}