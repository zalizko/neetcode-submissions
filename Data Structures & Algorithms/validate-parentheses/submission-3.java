class Solution {
    public boolean isValid(String s) {
        List<Character> stack = new ArrayList();
        int i=0;
        for(char c : s.toCharArray()) {
            System.out.printf("%d: %s", i++, stack.toString());
            if(c == '{' || c == '(' || c == '[') {
                stack.add(c);
            } else if( stack.isEmpty()) {
                return false;
            } else {
                char p = stack.get(stack.size() - 1);
                stack.remove(stack.size()-1);
                System.out.printf("c: %s, p: %s", c, p);
                if(    (c == ')' && p != '(')
                    || (c == '}' && p != '{')
                    || (c == ']' && p != '[')) {
                     return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
