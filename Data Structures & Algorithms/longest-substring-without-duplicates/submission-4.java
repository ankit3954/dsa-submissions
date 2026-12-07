class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r = 0;
        int maxLen = 0;
        HashSet<Character> hs = new HashSet<>();
        while(l < s.length() && r < s.length()){
            if(hs.contains(s.charAt(r))){
                // for(int i = l; i < r; i++){
                //     hs.remove(s.charAt(i));
                // }
                while(hs.contains(s.charAt(r))){
                    hs.remove(s.charAt(l));
                    l++;
                }
            }

            hs.add(s.charAt(r));
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }

        return maxLen;
    }
}
