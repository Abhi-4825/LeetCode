class Solution {
    public int minFallingPathSum(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int min =Integer.MAX_VALUE;
        int [][] dp =new int[row][col];
        for(int[] a:dp) Arrays.fill(a,Integer.MAX_VALUE);
        for (int i=col-1;i>=0;i--){
         min=Math.min(min,minPath(grid,row-1,i,row,dp));
        }
        return min;
    }
    private int minPath(int[][] grid, int row , int col , int n,int[][]dp ){
         
         if(row<0  || col<0 ) return Integer.MAX_VALUE;
         if(row==0) return grid[0][col];
         if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];
         int min =Integer.MAX_VALUE;
         for(int i=0;i<n;i++){
            if(i!=col)
             min=Math.min(min, minPath(grid,row-1,i,n,dp));
         }
         return dp[row][col]= min+grid[row][col];

    }
}