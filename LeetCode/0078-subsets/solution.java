class Solution {
    static ArrayList<Integer>list=new ArrayList<>();
    static ArrayList<List<Integer>>ans=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        list.clear();
        ans.clear();
    
	    findSolution(0,nums);
	   return ans;
    }
	public static void findSolution(int index,int nums[]){
	    ans.add(new ArrayList<>(list));
        for(int i=index;i<nums.length;i++){
	    list.add(nums[i]);
	        findSolution(i+1,nums);
	        list.remove(list.size()-1);
	        
	    }
}
}
