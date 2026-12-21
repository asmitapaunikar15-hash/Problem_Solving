class Solution {
    public String minWindow(String s, String t) {
        int low=0;
        int res=Integer.MAX_VALUE;
        int m=s.length();
        int n=t.length();
        String substr="";
        int start=0;
        int have[]=new int[256];
        int need[]=new int[256];
        for(int high=0;high<n;high++){
           int i=t.charAt(high);
           need[i]++;
        }
        for(int high=0;high<m;high++){
           int i=s.charAt(high);
           have[i]++;
           
            while(corr(have,need)){
                int len=high-low+1;
                if(res>len){
                    res=len;
                    start=low;
                }
                have[s.charAt(low)]--;
                low++;
            }//while
            
        }//for
        if(res==Integer.MAX_VALUE){
            return "";    
            }        
        return s.substring(start,(start+res));
    }
    boolean corr(int have[],int need[]){
            for(int j=0;j<256;j++){
                if(have[j]<need[j]){
                    return false;
                }}//for
                return true; 
        }  
}
