class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> have=new HashMap<>();
        HashMap<Character, Integer> need=new HashMap<>();
        need.put('b',1);
        need.put('a',1);
        need.put('l',2);
        need.put('o',2);
        need.put('n',1);
        int min=Integer.MAX_VALUE;
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            have.put(c,have.getOrDefault(c, 0)+1);
        }
        for(char c:need.keySet()){
            int res=(have.get(c)/need.get(c));
            min=Math.min(min,res);
        }
        return min;
    }
}
