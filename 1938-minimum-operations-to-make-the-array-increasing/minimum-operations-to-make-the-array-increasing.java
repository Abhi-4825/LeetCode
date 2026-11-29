class Solution {
    public int minOperations(int[] nums) {
        int len=nums.length;
        if(len==1) return 0;
        int moves=0;
        int prev=nums[0];
        for(int i=1;i<len;i++){
            if(nums[i]<=prev){
                moves+=(prev-nums[i]) +1;
                prev=prev+1;
            }
            else
              prev=nums[i];
        }
        return moves;
    }
}