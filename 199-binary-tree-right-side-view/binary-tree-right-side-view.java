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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> fl = new ArrayList<>();

        if(root == null) return fl;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> cl = new ArrayList<>();
             
            while(size > 0){
                TreeNode front = q.poll();
                cl.add(front.val);

                if(front.left != null) q.offer(front.left);
                if(front.right != null) q.offer(front.right);
                size--;
            }
            fl.add(cl.get(cl.size()-1));
        }

        return fl;
        
    }
}