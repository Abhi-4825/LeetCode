class Solution {
    public int minPathSum(int[][] grid) {
        int row=grid.length;
        int col=grid[0].length;
        int [][ ] dp=new int[row][col];
        for(int[] a:dp) Arrays.fill(a,Integer.MAX_VALUE);
        return minPath(grid,row-1,col-1,dp);
    }
    private int minPath(int[][] grid , int row, int col, int[] []dp){
        if(row<0 || col<0) return Integer.MAX_VALUE;
        if(row==0 && col==0) return grid[row][col];
        if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];
        int left=minPath(grid,row,col-1,dp);
        int top=minPath(grid,row-1,col,dp);
        return dp[row][col]=Math.min(left,top) + grid[row][col];
    }
}