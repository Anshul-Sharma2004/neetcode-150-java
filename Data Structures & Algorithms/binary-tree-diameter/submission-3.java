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
    private int maxDiameter = 0;

    public int maxHeight(TreeNode root) {
        if(root == null){
            return 0;
        }
        int fromLeft = maxHeight(root.left);
        int fromRight = maxHeight(root.right);
        
        int fromBoth = fromLeft + fromRight;
        maxDiameter = Math.max(maxDiameter, fromBoth);
        return 1 + Math.max(fromLeft, fromRight);
    }

    public int diameterOfBinaryTree(TreeNode root) {
        maxHeight(root);
        return maxDiameter;      
    }
}
