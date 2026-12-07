class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int []dp=new int [cost.length+1];
        Arrays.fill(dp,-1);
        tabulation(cost,dp);
        return dp[cost.length];
        
            }
    private int cost(int [] cost,int i,int[] dp){
            if(i<=1) return 0;
            if(dp[i]!=-1)return dp[i];
            int left=cost(cost,i-1,dp)+cost[i-1];
            int right=cost(cost,i-2,dp)+cost[i-2];
            return dp[i]=Math.min(left,right);
    }
    // tabulation 
    private void tabulation(int[] cost,int[] dp){
        dp[0]=0;
        dp[1]=0;
        for(int i=2;i<=cost.length;i++){
             int left=cost(cost,i-1,dp)+cost[i-1];
            int right=cost(cost,i-2,dp)+cost[i-2];
            dp[i]=Math.min(left,right);
        }
    }
}