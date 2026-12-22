class Solution {
    public int minDeletion(String s, int k) {
     int []  arr=new int[26];
    for(int i=0;i<s.length();i++){
        int index=s.charAt(i)-'a';
        arr[index]++;
    } 
    int dist=0;
    for(int i=0;i<26;i++){
        if(arr[i]>0) dist++;
    }
    if (dist==k)return 0;
    int rem=dist-k;
  
    Arrays.sort(arr);
    int index=0;
    while(arr[index]==0) index++;
    int deletion=0;
    for(int i=0;i<rem;i++){
       deletion+=arr[index];
       index++;
    }

   return deletion;

    }
}