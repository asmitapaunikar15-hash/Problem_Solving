class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map1=new HashMap<>();
        HashMap<Character, Character> map2=new HashMap<>();
        if(s.length()==t.length()){
            int n=s.length();
            for(int i=0;i<n;i++){
                char c=s.charAt(i);
                char c2=t.charAt(i);
                if(map1.containsKey(c) || map2.containsKey(c2)){
                if(!map1.containsKey(c) || !map2.containsKey(c2)){
                    return false;
                }//if

                if (!map1.get(c).equals(c2) || !map2.get(c2).equals(c)) {
                    return false;
                }//if
                }//if
                else {
                map1.put(c, c2);
                map2.put(c2, c);
            }//else            
            }//for    
        }//if
return true; 
    }
}
