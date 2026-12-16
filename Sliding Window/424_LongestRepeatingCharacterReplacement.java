class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int low=0;
        int res=0;
        int arr[]=new int[256];
        for(int high=0;high<n;high++){
            int idx=s.charAt(high);
            arr[idx]++;
            int len=high-low+1;
            int maximum = Arrays.stream(arr).max().getAsInt();
            int diff=len-maximum;
            while(diff>k){
                idx=s.charAt(low);
                arr[idx]--;
                low++;
                maximum = Arrays.stream(arr).max().getAsInt();;
                len=high-low+1;
                diff=len-maximum;
            }
            len=high-low+1;
            res=Math.max(res, len);
        }
        return res;
    }
}
