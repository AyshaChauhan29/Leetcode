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

    public void helper(TreeNode root, int val, int level, int depth) {

        if (root == null)
            return;

        if (level == depth - 1) {
            TreeNode left = new TreeNode(val);
            TreeNode right = new TreeNode(val);

            // preserve old subtrees
            left.left = root.left;
            right.right = root.right;

            //Attach new Nodes
            root.left = left;
            root.right = right;

            return;
        }
        
        helper(root.left, val, level + 1, depth);
        helper(root.right, val, level + 1, depth);
    }

    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        // Special case: insert at depth 1
        if (depth == 1) {
            TreeNode newRoot = new TreeNode(val);
            newRoot.left = root;
            return newRoot;
        }

        helper(root, val, 1, depth);

        return root;
    }
}