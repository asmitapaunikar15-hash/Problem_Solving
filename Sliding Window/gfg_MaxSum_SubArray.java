class Solution {
    public int maxSubarraySum(int[] arr, int k) {

        int n=arr.length;
        int sum=0;
        int low=0;
        int high=k-1;
        int res=0;
        for(int i=low;i<=high;i++){
            sum=sum+arr[i];
        }
        while(high<=n){
            res=Math.max(res,sum);
            low++;
            high++;
            if(high==n){
                break;
            }//if
            sum=sum-arr[low-1];
            sum=sum+arr[high];
            
        }//while
        return res;
    }
}
