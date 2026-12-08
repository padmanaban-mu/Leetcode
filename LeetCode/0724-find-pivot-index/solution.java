class Solution {
    public int pivotIndex(int[] nums) {
        long suffixSum[]=new long[nums.length+1];
        for(int i:nums){
            suffixSum[0]+=i;
        }
        for(int i=1;i<nums.length;i++){
            suffixSum[i]=suffixSum[i-1]-nums[i-1];
        }
        for(long i:suffixSum){
            System.out.println(i);
        }
        for(int i=0;i<nums.length;i++){
           long leftSum=suffixSum[0]-suffixSum[i];
           long rightSum=suffixSum[i+1];
           if(leftSum==rightSum){
            return i;
           }
        }
        return -1;
    }
    }
