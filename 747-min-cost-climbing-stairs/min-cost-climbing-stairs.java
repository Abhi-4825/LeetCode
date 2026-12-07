class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int []dp=new int [cost.length+1];
        Arrays.fill(dp,-1);
        return cost(cost,cost.length,dp);
            }
    private int cost(int [] cost,int i,int[] dp){
            if(i<=1) return 0;
            if(dp[i]!=-1)return dp[i];
            int left=cost(cost,i-1,dp)+cost[i-1];
            int right=cost(cost,i-2,dp)+cost[i-2];
            return dp[i]=Math.min(left,right);
    }
}