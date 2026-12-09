class Solution {

    public int mostFrequentChar(HashMap<Character, Integer> hm){
        int maxVal = 0;

        for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > maxVal) {
                maxVal = entry.getValue();
            }
        }

        return maxVal;
    }
    public int characterReplacement(String s, int k) {
        int res = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        int l = 0;

        for (int r = 0; r < s.length(); r++) {
            char rightChar = s.charAt(r);
            hm.put(rightChar, hm.getOrDefault(rightChar, 0) + 1);

            while ((r - l + 1) - mostFrequentChar(hm) > k) {
                char leftChar = s.charAt(l);
                hm.put(leftChar, hm.get(leftChar) - 1);
                l++; 
            }

            res = Math.max(res, r - l + 1);
        }

        return res;
    
}}
