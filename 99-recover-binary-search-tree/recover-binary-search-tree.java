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

    List<TreeNode> li = new ArrayList<>();

    void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        li.add(root);                        
        inorder(root.right);
    }

    public void recoverTree(TreeNode root) {
        inorder(root);

        TreeNode first = null;
        TreeNode second = null;

        for (int i = 0; i < li.size() - 1; i++) {
            if (li.get(i).val > li.get(i + 1).val) {
                if (first == null) {
                    first = li.get(i); 
                }
                second = li.get(i + 1); 
            }
        }

        // swap the VALUES of the two wrong nodes (this changes the real tree)
        int temp = first.val;
        first.val = second.val;
        second.val = temp;

    }
}