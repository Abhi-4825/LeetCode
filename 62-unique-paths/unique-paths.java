class Solution {
    public int uniquePaths(int m, int n) {
        int [] [] arr=new int[m][n];
        for(int[] a:arr) Arrays.fill(a,-1);
        return getPath(m-1,n-1,arr);
    }
    private int getPath(int m,int n, int[][] arr){
        
        if(m==0 || n==0) return 1;
        if(m<0 || n<0) return 0;
        if(arr[m][n]!=-1) return arr[m][n];
        int right=getPath(m,n-1,arr);
        int top=getPath(m-1,n,arr);
        return arr[m][n]=right+top;
    }
}