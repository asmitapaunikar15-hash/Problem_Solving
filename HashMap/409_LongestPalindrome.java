class Solution {
    public int longestPalindrome(String s) {
        HashMap <Character, Integer> freq=new HashMap<>();
        int count=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq.put(c, freq.getOrDefault(c,0)+1);
        }
        boolean odd = false;
        for(char c:freq.keySet()){
            
            if(freq.get(c)%2==0){
                count=count+freq.get(c);
            }
            else if(freq.get(c)%2==1){
                odd=true;
                count+=freq.get(c)-1;
            }
            
        }
        if(odd==true){
        return count+1;
        }
        else{return count;}}
}
