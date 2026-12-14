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
    void util(TreeNode root, List<String> res, StringBuilder sb){
        if(root == null) return;

        int len = sb.length();

        if(sb.length() == 0){
            sb.append(root.val);
        } else{
            sb.append("->"+root.val);
        }

        if(root.left == null && root.right == null){
            res.add(sb.toString());
            sb.setLength(len);
            return;
        }

        util(root.left, res, sb);
        
        util(root.right, res, sb);

        sb.setLength(len);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();

        StringBuilder str = new StringBuilder();

        util(root, res, str);

        return res;
    }
}