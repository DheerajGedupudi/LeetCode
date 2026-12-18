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
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> map = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        for (int[] arr : descriptions)
        {
            int p = arr[0];
            int c = arr[1];
            map.putIfAbsent(p, new TreeNode(p));
            map.putIfAbsent(c, new TreeNode(c));
            if (arr[2]==0)
            {
                map.get(p).right = map.get(c);
            }
            else
            {
                map.get(p).left = map.get(c);
            }
            children.add(c);
        }
        for (int nodeVal : map.keySet())
        {
            if (children.contains(nodeVal)==false)
            {
                return map.get(nodeVal);
            }
        }
        return null;
    }
}