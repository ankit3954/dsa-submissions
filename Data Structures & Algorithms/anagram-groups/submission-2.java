class Solution {

    public String sortString(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String res = new String(chars);
        return res;
    }
    
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>>hm = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for(int i = 0; i < strs.length; i++){
            String sorted = sortString(strs[i]);
            hm.computeIfAbsent(sorted, k -> new ArrayList<>()).add(strs[i]);
        }

        for(Map.Entry<String, List<String>> entry: hm.entrySet()){
            res.add(entry.getValue());
        }

        return res;

    }
}
