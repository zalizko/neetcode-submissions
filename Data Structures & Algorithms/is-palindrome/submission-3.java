class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]+", "").toUpperCase();
        if(s.isEmpty()){
            return true;
        }
        char[] chars = s.toCharArray();
        int i=0;
        int j=chars.length - 1;
        do {
            if(chars[i++] != chars[j--]) {
                return false;
            }
        } while(i<j);
        return true;
    }
}
