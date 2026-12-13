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
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        TreeNode node = removeLeafNodesRec(root, target);

        return node;
    }

    public TreeNode removeLeafNodesRec(TreeNode node, int target){
        if(node == null){
            return null;
        }

        node.right = removeLeafNodesRec(node.right, target);
        node.left = removeLeafNodesRec(node.left, target);

        if((node.val == target) && (node.right == null) && (node.left == null)){
            return null;
        }

        return node;
    }
}