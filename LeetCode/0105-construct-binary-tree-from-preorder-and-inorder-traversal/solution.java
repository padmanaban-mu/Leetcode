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
   static int preIndex;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preIndex=0;
        return findSolution(preorder,inorder,0,inorder.length-1);
    }
    public static TreeNode findSolution(int [] preorder,int [] inorder,int start, int end){
        if(start>end){
            return null;
        }
        int rootValue=preorder[preIndex++];
        TreeNode root=new TreeNode(rootValue);
        int index=0;
        for(int i=start;i<=end;i++){
            if(inorder[i]==rootValue){
                index=i;
                break;
            }
        }
        root.left=findSolution(preorder,inorder,start,index-1);
        root.right=findSolution(preorder,inorder,index+1,end);
        return root;
    }
}
