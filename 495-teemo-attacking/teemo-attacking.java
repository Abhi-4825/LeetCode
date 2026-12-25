class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int time =0;
        int j=-1;
        for(int i=0;i<timeSeries.length;i++){
           if(timeSeries[i]<=j)
               time=(time + duration) -(j-timeSeries[i]+1);
           else{
               time+=duration;
           } 
           j=timeSeries[i]+duration-1;
        }
        return time ;
    }
}