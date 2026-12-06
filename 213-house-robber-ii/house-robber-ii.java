class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
       int[] dp1=new int[nums.length];
       int[] dp2=new int[nums.length];
       Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
       int zeroIndex=max(nums,nums.length-2,0,dp1);
       int noZeroIndex=max(nums,nums.length-1,1,dp2);
       return Math.max(zeroIndex,noZeroIndex);
    }
    private int max(int[] nums ,int index,int start, int[] dp){
        if(index<start) return 0;
        if(index ==start) return nums[index];
        if(dp[index]!=-1) return dp[index];
        int pick=max(nums,index-2,start,dp)+nums[index];
        int notPick=max(nums, index-1,start,dp);
        return dp[index]= Math.max(pick,notPick);

    }
}