class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        int root=a;
        if(edges[1][0]==a) return a;
        if(edges[1][0]==b) return b;
        if(edges[1][1]==a) return a;
        if(edges[1][1]==b) return b;
        return root ;
    }
}