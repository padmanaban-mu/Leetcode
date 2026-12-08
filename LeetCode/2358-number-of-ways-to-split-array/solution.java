class Solution {
    public int waysToSplitArray(int[] nums) {
        int count=0;
        long suffixSum[]=new long[nums.length+1];
        for(int i:nums){
            suffixSum[0]+=i;
        }
        for(int i=1;i<nums.length;i++){
            suffixSum[i]=suffixSum[i-1]-nums[i-1];
        }
        // for(long i:suffixSum){
        //     System.out.print(i+" ");
        // }
        for(int i=0;i<nums.length-1;i++){
            if(suffixSum[0]-suffixSum[i+1]>=suffixSum[i+1]){
                count++;
            }
        }
        return count;
    }
}
