class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int low=0;
        int res=0;
        int zero=0;
        for(int high=0;high<n;high++){
            int i=nums[high];
            if(i==0){zero++;}
            int len=high-low+1;
    
            while(zero>k){
                i=nums[low];
                if(i==0){
                zero--;
                }
                low++;
                len=high-low+1;
            }
            len=high-low+1;
            res=Math.max(res,len);
        }
        return res;
    }
}
