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

//Truong Thi My Duyen
class Solution {
    private int max;

    public boolean isBalanced(TreeNode root) {
        max = 0;
        dfs(root);
        if (max > 1) return false;
        return true;    
    }

    private int dfs(TreeNode node) {
        if (node == null) return 0;
        
        int left = dfs(node.left);
        int right = dfs(node.right);

        max = Math.max(max, Math.abs(left-right));

        return 1 + Math.max(left, right);
    }
}
