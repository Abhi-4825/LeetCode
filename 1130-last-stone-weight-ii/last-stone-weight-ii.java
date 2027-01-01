class Solution {
    public int lastStoneWeightII(int[] stones) {
        int totalsum=0;
        for(int a:stones) totalsum+=a;
        int n=stones.length;
        Boolean [][] dp=new Boolean[n][totalsum+1];
       
        int min=totalsum;
        for(int i=0;i<=totalsum/2;i++){
            if( getWeight(stones,n-1,i,dp))
            min=Math.min(min,totalsum-2*i);
        }
        return min;
    }
    private boolean getWeight(int[] stones, int index,int target, Boolean[][]dp){
       if(index<0) return false;
       if(target==0) return true;
       if(index==0) return stones[index]==target;
       if(dp[index][target]!=null) return dp[index][target];
       boolean notTake=getWeight(stones,index-1,target,dp);
       boolean take =false;
       if(target>=stones[index]) take=getWeight(stones,index-1,target-stones[index],dp);

       return dp[index][target]=take | notTake;
    }
}