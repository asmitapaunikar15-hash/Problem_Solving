class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low=0;
        int res=Integer.MAX_VALUE;
        int sum=0;
        int n=nums.length;
        for(int high=0;high<n;high++){
            int i=nums[high];
            int len=high-low+1;
            sum+=i;
            while(sum>=target){
                len=high-low+1;
                res=Math.min(res,len);
                sum=sum-nums[low];
                low++;
            }//while
        }//for
        if(res==Integer.MAX_VALUE){return 0;}
        else{
        return res;}
    }
}
