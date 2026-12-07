class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int low=0;
        double maxAvg=Integer.MIN_VALUE;
        double avg;
        int high=0;
        int sum=0;
       
        while(high<n){
                sum=sum+nums[high];
                int len=high-low+1;
                if(len==k){
                    avg=(double)sum/k;
                    maxAvg=Math.max(maxAvg,avg);
                    sum=sum-nums[low];
                    low++;
                }//if
                high++; 
            }//while 
        return maxAvg;
    }
}
