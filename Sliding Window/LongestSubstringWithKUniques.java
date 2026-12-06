class Solution {
    public int longestKSubstr(String s, int k) {
        int n=s.length();
        int low=0;
        int res=-1;
        Map<Character, Integer> freq=new HashMap<>();
        for(int high=0;high<n;high++){
            char c = s.charAt(high);
            freq.put(c, freq.getOrDefault(c,0)+1);
            while(freq.size()>k){
                char leftchar=s.charAt(low);
                freq.put(leftchar, freq.get(leftchar)-1);
                if(freq.get(leftchar)==0){
                    freq.remove(leftchar);
                }//if
                low++;
            }//while
            if(freq.size()==k){
                int len=high-low+1;
                res=Math.max(res, len);
            }
        }//for
        return res;
    }
}
