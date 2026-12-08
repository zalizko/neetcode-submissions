class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap();
        for(int i=0; i < strs.length; i++) {
            String str = strs[i];
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorterString = new String(chars);
            if(!map.containsKey(sorterString)){
                var list = new ArrayList<String>();
                list.add(str);
                map.put(sorterString, list);
            } else {
                map.get(sorterString).add(str);
            }
        }
        return map.values().stream().toList();
    }
}
