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

    public int maxHeight(TreeNode root) {
        if(root == null){
            return 0;
        }
        
        int max=1+ Math.max(maxHeight(root.left), maxHeight(root.right));
        return max;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }

        int fromLeft= diameterOfBinaryTree(root.left);
        int fromRight= diameterOfBinaryTree(root.right);
        int fromBoth=(maxHeight(root.left)-1) + 2 + (maxHeight(root.right)-1);
        int result=Math.max(fromLeft, Math.max(fromRight, fromBoth));
        return result;       
    }
}
