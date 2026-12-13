class Solution {
    public long countPairs(int[] nums, int d) {
        if(nums==null||nums.length==0){
            return 0;
        }
        int n=nums.length;
        long ans=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int j=d;j<n;j++){
            int i=j-d;
            int previousSum=digitSum(nums[i]);
            map.put(previousSum,map.getOrDefault(previousSum,0)+1);
            int currentSum=digitSum(nums[j]);
            ans+=map.getOrDefault(currentSum,0);
        }
        return ans;
    }
    public static int digitSum(int num){
        if(num<10){
            return num;
        }
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
}
