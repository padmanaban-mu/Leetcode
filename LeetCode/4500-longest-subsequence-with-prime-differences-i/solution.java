class Solution {
    public int longestGoodSubsequence(int[] nums) {
        if(nums==null ||nums.length==0){
            return 0;
        }
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,1);
        int max=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                int diff=Math.abs(i-j);
                if(isPrime(diff)){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            max=Math.max(max,dp[i]);
        }
        return max;
    }
    public static boolean isPrime(int num){
        if(num<=1){
            return false;
        }
        int i=2;
        while(i*i<=num){
            if(num%i==0){
                return false;
            }
            i++;
        }
        return true;
    }
}
