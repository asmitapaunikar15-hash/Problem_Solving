class Solution {
    public int totalFruit(int[] fruits) {
       int n=fruits.length;
       int res=-1;
       int low=0;
       HashMap <Integer, Integer> freq=new HashMap<>();
       for(int high=0;high<n;high++){
        int k=fruits[high];
        freq.put(k, freq.getOrDefault(k, 0)+1);
        while(freq.size()>2){
            int left=fruits[low];
            freq.put(left, freq.get(left)-1);
            if(freq.get(left)==0){
                freq.remove(left);
            }
            low++;
        }
        if(freq.size()<=2){
            int len=high-low+1;
            res=Math.max(res, len);
        }
       }
       return res;
    }
}
