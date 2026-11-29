class Solution {
    public int minMoves(int[] nums) {
        
        int smallest=nums[0];
        for(int i:nums) smallest=Math.min(smallest,i);
        int m=0;
        for(int i:nums)m+=Math.abs(i-smallest); 
        return m;
    }
}