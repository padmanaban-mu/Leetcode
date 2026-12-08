class Solution {
    public int minimumAverageDifference(int[] nums) {
       long suffixSum[]=new long[nums.length+1];
        for(int i:nums){
            suffixSum[0]+=i;
        }
        for(int i=1;i<nums.length;i++){
            suffixSum[i]=suffixSum[i-1]-nums[i-1];
        }
        // for(long i:suffixSum){
        //     System.out.println(i+" ");
        // }
      long min=Integer.MAX_VALUE;
        int index=0;
        for(int i=0;i<nums.length;i++){
            long first=suffixSum[0]-suffixSum[i+1];
            long second=i+1;
            long third=suffixSum[i+1];
            long fourth=nums.length-i-1;
            long leftAverage=first/second;
            long rightAverage = (fourth == 0) ? 0 : third/fourth;
            long average=Math.abs(leftAverage-rightAverage);
            if(min>average){
                min=average;
                index=i;
            }
        }
        return index;
    }
}
