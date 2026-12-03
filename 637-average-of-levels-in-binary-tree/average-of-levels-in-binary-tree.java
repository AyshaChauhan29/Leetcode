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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();

        if (root == null)
            return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int level = 0;   //a var to indicate the level
        double avg = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> cl = new ArrayList<>();

            while (size > 0) {
                TreeNode front = q.poll();
                cl.add(front.val);

                if (front.left != null)
                    q.offer(front.left);
                if (front.right != null)
                    q.offer(front.right);
                size--;

            }
           
           //to find the avg of every cl and storing it in ans list
            double sum = 0;
            for(int i=0; i<cl.size(); i++){
                sum += cl.get(i);
            }

            avg = sum / cl.size();

            ans.add(avg);
            level++;
        }

        return ans;
    }
}