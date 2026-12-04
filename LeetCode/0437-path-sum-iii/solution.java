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
    static int count;
    public int pathSum(TreeNode root, int targetSum) {
        count=0;
        if(root==null){
            return 0;
        }
        findSolution(root,targetSum);
        return count;
    }
    public static void findSolution(TreeNode root,int targetSum){
        if(root==null){
            return;
        }
       solve(root,0,targetSum);
        findSolution(root.left,targetSum);
        findSolution(root.right,targetSum);
    }
    public static void solve(TreeNode root,long sum, int targetSum){
        if(root==null){
            return;
        }
        sum+=root.val;
        if(sum==targetSum){
            count++;
        }
        solve(root.left,sum,targetSum);
        solve(root.right,sum,targetSum);
    }
}
