class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map =new HashMap<>();
        for (String a:arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        int pos=0;
        for(String s:arr){
            if(map.get(s)==1)pos++;
            if(pos==k)
             return s;
        }
        return "";
    }
}