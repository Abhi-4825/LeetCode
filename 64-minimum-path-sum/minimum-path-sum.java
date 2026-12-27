class Solution {
    public int minPathSum(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int [][ ] dp=new int[row][col];
        dp[0][0]=grid[0][0];
        for(int i=1;i<row;i++) dp[i][0]=dp[i-1][0]+grid[i][0];
        for(int i=1;i<col;i++) dp[0][i]=dp[0][i-1]+grid[0][i];
        for(int i=1;i<row;i++){
            for(int j=1;j<col;j++){
                dp[i][j]=Math.min(dp[i-1][j],dp[i][j-1]) + grid[i][j];
            }
        }
        return dp[row-1][col-1];
    }
    //memoization -fill dp with MAX_VALUE
    private int minPath(int[][] grid , int row, int col, int[] []dp){
        if(row<0 || col<0) return Integer.MAX_VALUE;
        if(row==0 && col==0) return grid[row][col];
        if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];
        int left=minPath(grid,row,col-1,dp);
        int top=minPath(grid,row-1,col,dp);
        return dp[row][col]=Math.min(left,top) + grid[row][col];
    }
}