class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        int low=0;
        int high=0;
        HashMap<Integer, Integer> freq=new HashMap<>();
        while(high<n){
            int curr=low;
            int i=nums[low];
           if(freq.containsKey(i)){
            int prev=freq.get(i);
            int diff=curr-prev;
            if(diff<=k){
                return true;
            }//if
           }
           freq.put(i,curr);
           low++;
           high++;
        }//while
        return false;
    }
}
