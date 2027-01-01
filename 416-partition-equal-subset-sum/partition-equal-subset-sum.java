class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int num:nums)sum+=num;
        if(sum%2!=0) return false; 

        Boolean[][] dp=new Boolean[n][sum/2 +1];
        return partition(nums,n-1,sum/2,dp);
    }

    private boolean partition(int[] nums , int index,int target, Boolean [][] dp){
        if(index<0) return false;
        if(target==0) return true ;
        if(index==0) return nums[index]==target;
        if(dp[index][target]!=null) return dp[index][target];
        boolean notTake=partition(nums,index-1,target,dp);
        boolean take=false;
        if(target>nums[index]) take=partition(nums,index-1,target-nums[index],dp);
        return dp[index][target]=notTake | take;
    }
    
}