class Solution {
    public boolean isValid(String s) {
        List<String> brackets = new ArrayList();
        brackets.add("()");
        brackets.add("{}");
        brackets.add("[]");
        
        boolean replaced;
        do {
            replaced = false;
            for(String b : brackets) {
                String newString = s.replace(b, "");
                if(!replaced && !newString.equals(s)){
                    replaced = true;
                }
                s = newString;
            }
        } while(replaced);
        return s == "";
    }
}
