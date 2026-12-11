class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> freq=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int s=nums[i];
            freq.put(s, freq.getOrDefault(s, 0)+1);
            if(freq.get(s)>=2){
                return true;
            }
        }
        return false;
    }
}
