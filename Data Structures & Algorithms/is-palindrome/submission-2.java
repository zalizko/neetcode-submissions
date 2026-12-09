class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]+", "").toUpperCase();
        System.out.println(s);
        if(s.isEmpty()){
            return true;
        }
        char[] chars = s.toCharArray();
        int i=0;
        int j=chars.length - 1;
        do {
            System.out.printf("%d=%d, %s=%s\n", i, j, chars[i], chars[j]);
            if(chars[i++] != chars[j--]) {
                return false;
            }
        } while(i<j);
        return true;
    }
}
