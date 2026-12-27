class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
     int row=triangle.size();
     int col=triangle.get(row-1).size();
     int [][] dp=new int[row][col];
     for(int[] a:dp) Arrays.fill(a,Integer.MAX_VALUE);
    int ans = Integer.MAX_VALUE;
        for (int c = col-1; c >= 0; c--) {
            ans = Math.min(ans, total(triangle, row - 1, c, dp));
        }
        return ans;
    

    }
    private int total(List<List<Integer>> triangle, int row, int col,int[][] dp){

     if(row<0 || col<0 || col>=triangle.get(row).size()) return Integer.MAX_VALUE;
     if(row==0 && col==0) return triangle.get(row).get(col);
     if(dp[row][col]!=Integer.MAX_VALUE)return dp[row][col];
     int p1=total(triangle,row-1,col,dp);
     int p2=total(triangle,row-1,col-1,dp);
     return dp[row][col]=Math.min(p1,p2)+triangle.get(row).get(col);


    }
   

}