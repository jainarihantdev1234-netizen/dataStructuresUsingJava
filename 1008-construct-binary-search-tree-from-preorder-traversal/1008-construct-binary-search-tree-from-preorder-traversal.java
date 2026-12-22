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
    TreeNode bstFormation(TreeNode root,int[] preorder,int i,int n){
        
        if(root == null){
            root = new TreeNode(preorder[i]);
            root.left = null;
            root.right = null;
            return root;
        }
        else if(root.val > preorder[i]){
            root.left = bstFormation(root.left,preorder,i,n);
        }
        else if(root.val < preorder[i]){
            root.right = bstFormation(root.right,preorder,i,n);
        }
        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        int n = preorder.length;
        TreeNode root = null;
        for(int i = 0;i < n;i++){
            root = bstFormation(root,preorder,i,n);
        }
        return root;
    }
}