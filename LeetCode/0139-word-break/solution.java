class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String>set=new HashSet<>();
        for(String i:wordDict){
            set.add(i);
        }
        Boolean dp[]=new Boolean[s.length()];
          return findSolution(s,set,0,dp);
    }
    public static boolean findSolution(String s,HashSet<String>set,int index,Boolean dp[]){
        if(index==s.length()){
            return true;
        }
        if(dp[index]!=null){
            return dp[index];
        }
        for(int i=index+1;i<=s.length();i++){
            String word=s.substring(index,i);
            if(set.contains(word)){
            if(findSolution(s,set,i,dp)){
                dp[index]=true;
                return true;
            }
        }
    }
    dp[index]=false;
    return false;
}
}
