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
    int sum = 0;
    List<Integer> li = new ArrayList<>();

    public List<Integer> inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            li.add(root.val);
            inorder(root.right);
        }
        return li;
    }

    public TreeNode bstToGst(TreeNode root) {
    //   inorder(root);
    
    //   int sum = 0;
    //   for(int i=0; i<li.size(); i++){
    //     sum = 0;
    //     for(int j=i; j<li.size(); j++){
    //         sum += li.get(j);
    //     }
    //     TreeNode gst = new TreeNode(sum);
    //     gst.left = bstToGst(root.left);
    //     gst.right = bstToGst(root.right);
    //   }

    //   return gst;


      //APPROACH : just traverse the BST in Reverse Inorder: Right → Root → Left.
      if(root == null) return null;

        bstToGst(root.right);

        sum += root.val;
        root.val = sum;

        bstToGst(root.left);

        return root;
    }
}