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
    static List<List<Integer>> result;
    static List<Integer> list;
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        list=new ArrayList<>();
        result=new ArrayList<>();
        findSolution(root,targetSum);
        return result;
    }
    public static void findSolution(TreeNode root,int targetSum){
        if(root==null){
            return;
        }
        list.add(root.val);
        targetSum-=root.val;
        if(root.left==null && root.right==null && targetSum==0){
                result.add(new ArrayList<>(list));    
        }
        findSolution(root.left,targetSum);
        findSolution(root.right,targetSum);
        list.remove(list.size()-1);
    }
}
