class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map=new HashMap<>();
       
        int n=strs.length;
        for(int i=0;i<n;i++){
            String s=strs[i];
            char arr[]=s.toCharArray();
            Arrays.sort(arr);
            String key=new String(arr);
            if(!map.containsKey(key)){
                List<String> list=new ArrayList<>();
                list.add(s);
                map.put(key,list);
            }
            else{
                List<String> list = map.get(key);
                list.add(s);
                
            }
        }
       
        return new ArrayList(map.values());

    }
}
