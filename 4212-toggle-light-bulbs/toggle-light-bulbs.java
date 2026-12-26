class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        boolean [] array=new boolean[101];
        for(int a:bulbs){
            array[a]= !array[a];
        }
        for(int i=1;i<101;i++) if(array[i])l.add(i);
        return l;
    }
}