class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int s=nums[i];
            if(map.containsKey(s)){
                return true;
            }
            map.put(s,1);
        }
        return false;
    }
}
