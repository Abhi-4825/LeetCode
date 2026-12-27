class Solution {
       // top-down approach -tabulation
    public int uniquePaths(int m, int n) {
        int [][] dp= new int [m][n];
        for(int i=0;i<dp.length;i++){
            dp[i][0]=1;
        }
        for(int i=0;i<dp[0].length;i++)dp[0][i]=1;
        
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
        
    }
    // memoization approach -  initialize the arr with -1 
    private int getPath(int m,int n, int[][] arr){
        
        if(m==0 || n==0) return 1;
        if(m<0 || n<0) return 0;
        if(arr[m][n]!=-1) return arr[m][n];
        int right=getPath(m,n-1,arr);
        int top=getPath(m-1,n,arr);
        return arr[m][n]=right+top;
    }

 

}