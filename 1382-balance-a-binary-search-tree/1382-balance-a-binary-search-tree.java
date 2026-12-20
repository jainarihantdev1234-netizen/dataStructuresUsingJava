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
    // public int arrayForm(TreeNode root,ArrayList<Integer> arr,int count){
    //     if(root == null) return count;
    //     count = arrayForm(root.left,arr,count);
    //     arr.add(root.val);
    //     count++;
    //     count = arrayForm(root.right,arr,count);
    //     return count;
    // }
    // public TreeNode bst(ArrayList<Integer> arr,int lo,int high ){
    //     if(lo > high) return null;
    //     TreeNode root = new TreeNode();
    //     int mid = lo + (high-lo)/2;
    //     root.val = arr.get(mid);
    //     root.left = bst(arr,lo,mid-1);
    //     root.right = bst(arr,mid+1,high);
    //     return root;
    // }
    public int arrayForm(TreeNode root,ArrayList<TreeNode> arr,int count){
        if(root == null) return count;
        count = arrayForm(root.left,arr,count);
        arr.add(root);
        count++;
        count = arrayForm(root.right,arr,count);
        return count;
    }
    public TreeNode bst(ArrayList<TreeNode> arr,int lo,int high ){
        if(lo > high) return null;
        int mid = lo + (high-lo)/2;
        arr.get(mid).left = bst(arr,lo,mid-1);
        arr.get(mid).right = bst(arr,mid+1,high);
        return arr.get(mid);
    }
     public TreeNode balanceBST(TreeNode root) {
        // ArrayList<Integer> arr = new ArrayList<>();
        // int n = arrayForm(root,arr,0);
        // return bst(arr,0,n-1); 
        ArrayList<TreeNode> arr = new ArrayList<>();
        int n = arrayForm(root,arr,0);
        return bst(arr,0,n-1);
    }

}