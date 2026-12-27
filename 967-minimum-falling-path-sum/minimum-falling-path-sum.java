class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
    
        int [] [] dp=new int [n][n];
        for(int [] a:dp) Arrays.fill(a, Integer.MIN_VALUE);
int ans=Integer.MAX_VALUE;
for(int col=n-1;col>=0;col--) ans=Math.min(ans,minPath(matrix,n-1,col,dp));
return ans;
            }
    private int minPath(int[] [] matrix, int row , int col, int [][] dp){
        if(row<0 || col<0 || col>=matrix.length) return Integer.MAX_VALUE;
        if(row==0) return matrix[0][col];
       if (dp[row][col] != Integer.MIN_VALUE) {
            return dp[row][col];
        }
        int p1=minPath(matrix, row-1,col-1,dp);
        int p2=minPath(matrix, row-1,col,dp);
        int p3=minPath(matrix, row-1,col+1,dp);
        return dp[row][col]= Math.min(Math.min(p1,p2),p3) + matrix[row][col];
    }
}