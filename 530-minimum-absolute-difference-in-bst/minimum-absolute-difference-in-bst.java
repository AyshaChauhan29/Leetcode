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

    List<Integer> li = new ArrayList<>();

    public List<Integer> inorder(TreeNode root){
       if(root != null){
          inorder(root.left);
          li.add(root.val);
          inorder(root.right);
       }
       return li;
    }

    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        int min = Integer.MAX_VALUE;

        for(int i=0; i<li.size()-1; i++){
            int diff = Math.abs(li.get(i) - li.get(i+1));
            min = Math.min(min, diff);
        }
        return min;
    }
}