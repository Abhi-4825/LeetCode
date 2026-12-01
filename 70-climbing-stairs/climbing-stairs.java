class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
      return  rec(n,dp);
    }
    private int rec(int n,int[] dp){
        if(n<=2) return n;
        if(dp[n]!=-1) return dp[n];
        int ways= rec(n-1,dp) + rec(n-2,dp);
        dp[n]=ways;
        return ways;
    }

}