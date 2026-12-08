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

    //List<Integer> li = new ArrayList<>();

    HashSet<Integer> set = new HashSet<>();

    // public List<Integer> inorder(TreeNode root){
    //     if(root != null){
    //         inorder(root.left);
    //         li.add(root.val);
    //         inorder(root.right);
    //     }
    //     return li;
    // }

    public boolean findTarget(TreeNode root, int k) {
        //inorder(root);

        // for(int i=0; i<li.size(); i++){
        //     for(int j=i+1; j<li.size(); j++){
        //         if(li.get(i) + li.get(j) == k) return true;
        //     }
        // }
        // return false;

        // int i = 0;
        // int j = li.size() - 1;

        // while (i < j) {
        //     int sum = li.get(i) + li.get(j);

        //     if (sum == k) {
        //         return true;
        //     }
        //     else if (sum < k) {
        //         i++;
        //     }
        //     else {
        //         j--;
        //     }
        // }

        // return false;


        if (root == null) {
            return false;
        }

        int target = k - root.val;

        if (set.contains(target)) {
            return true;
        }

        set.add(root.val);

        return findTarget(root.left, k) ||
               findTarget(root.right, k);
    }
}