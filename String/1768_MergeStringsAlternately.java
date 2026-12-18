class Solution {
    public String mergeAlternately(String word1, String word2) {
        String s="";
        int n=Math.max(word1.length(),word2.length());
        int i=0;
    
        while(i<n){
            if(i<word1.length()){
            s+=word1.charAt(i);
            }
            if(i<word2.length()){
            s+=word2.charAt(i);
            }
            i++;
        }
        return s;
    }
}
