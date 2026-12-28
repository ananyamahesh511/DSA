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
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> ls = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if(root == null) return ls;
        else{
            q.add(root);

            while(!q.isEmpty()){
                int size = q.size();
                int maxi = Integer.MIN_VALUE;
                
                for(int i=0; i<size; i++){
                    TreeNode node = q.remove();

                    maxi = Math.max(maxi, node.val);

                    if(node.left != null) q.add(node.left);
                    if(node.right != null) q.add(node.right);
                }

                ls.add(maxi);
            }
        }

        return ls;
    }
}