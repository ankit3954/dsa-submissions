class Solution {
    public boolean isPalindrome(String s) {
        if(s.length() == 1) return true;

        for(int i = 0, j = s.length()-1; i <= j; ){
            char start = Character.toLowerCase(s.charAt(i));
            char last = Character.toLowerCase(s.charAt(j));
            if((start < 97 || start > 122) && (start < 48 || start > 57)){
                i++;
                continue;
            }
            if((last < 97 || last > 122) && (last < 48 || last > 57)){
                j--;
                continue;
            }

            if(start == last){
                i++;
                j--;
            }else{
                return false;
            }
        }

        return true;
    }
}
