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
    public boolean isEvenOddTree(TreeNode root) {
        if (root == null)
            return true;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int level = 0; //a var to indicate the level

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

            // odd values + strictly increasing
            if (level % 2 == 0) {
                for (int i = 0; i < cl.size(); i++) {
                    if (cl.get(i) % 2 == 0)
                        return false; //should be odd

                    if (i > 0 && cl.get(i) <= cl.get(i - 1))
                        return false;
                }
            }

            // Odd level: even values + strictly decreasing
            else {
                for (int i = 0; i < cl.size(); i++) {
                    if (cl.get(i) % 2 != 0)
                        return false;

                    if (i > 0 && cl.get(i) >= cl.get(i - 1))
                        return false;
                }
            }

            level++;
        }

        return true;
    }
}