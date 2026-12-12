class Solution {
    public long maxProduct(int[] nums) {
        long first=0;
        long second=0;
        for(int i:nums){
            i=Math.abs(i);
            if(i>first){
                second=first;
                first=i;
            }
            else if(i>second){
                second=i;
            }
        }
        return first*second*100000;
    }
}
