class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        int low=0;
        int high=k-1;
        int min=Integer.MAX_VALUE;
        while(high<n){
            int diff=nums[high]-nums[low];
            min=Math.min(min,diff);
            low++;
            high++;
        
    }//while
    return min;
}//public
}//class
