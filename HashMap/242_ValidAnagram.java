class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> freq=new HashMap<>();
        if(s.length()==t.length()){
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0)+1);
        }
        for(int i=0;i<t.length();i++){
            char c = t.charAt(i);
            if(freq.getOrDefault(c,0)>0){
                freq.put(c, freq.get(c)-1);
            }
            else{return false;}
        }
        return true;}
        else{return false;}
    }
}
