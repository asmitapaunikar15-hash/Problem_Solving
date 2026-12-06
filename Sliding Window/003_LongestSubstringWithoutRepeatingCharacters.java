class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low=0;
        int res=0;
        int n=s.length();
        HashMap <Character, Integer> freq=new HashMap<>();
        for(int high=0;high<n;high++){
            int k=high-low+1;
            char c=s.charAt(high);
            freq.put(c,freq.getOrDefault(c,0)+1);
            while(freq.size()<k){
                char left=s.charAt(low);
                freq.put(left, freq.get(left)-1);
                if(freq.get(left)==0){
                    freq.remove(left);
                }
                low++;
                k=high-low+1;
            }//while
            int len=high-low+1;
            res=Math.max(res,len);
        }//for
        return res;
    }
}
