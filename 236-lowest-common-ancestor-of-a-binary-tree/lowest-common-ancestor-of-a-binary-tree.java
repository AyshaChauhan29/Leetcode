/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    // public boolean checkNode(TreeNode root, TreeNode x){
    //     if(root == x) return true;

    //     boolean left = checkNode(root.left, x);
    //     boolean right = checkNode(root.right, x);

    //     return left || right;
    // }


    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;

        if(root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left != null && right != null) {
            return root;
        }

        if(left != null) return left;

        return right;

    //     if(p == q) return p;

    //     if(root == p || root == q) {
    //         return root;
    //     }
        
    //     boolean leftP = checkNode(root.left, p);
    //     boolean rightQ = checkNode(root.right, q);

    //     if(leftP == true || rightQ == false) {
    //         return root;
    //     }
        
    //     if(leftP == false && rightQ  == false){
    //         return root;
    //     }
        
    //     if(leftP == true && rightQ  == false){
    //         return lowestCommonAncestor(root.left, p, q);
    //     }
        
    //     if(leftP == false && rightQ == true){
    //         return lowestCommonAncestor(root.right, p, q);
    //     }
    //    return root;    //non executable

        // List<TreeNode> ans = new ArrayList<>();
        
        // TreeNode leftP = checkNode(root.left, p);
        // TreeNode rightQ = checkNode(root.right, q);

        // li.add(leftP);

    }
}