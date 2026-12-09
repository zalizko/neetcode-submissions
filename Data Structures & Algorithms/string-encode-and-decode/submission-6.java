class Solution {

    private final static String EMPTY = "-";

    public String encode(List<String> strs) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < strs.size(); i++) {
            String s = strs.get(i);

            if (s != "") {
                sb.append(Base64.getEncoder().encodeToString(s.getBytes()));
            } else {
                sb.append(EMPTY);
            }
            sb.append(",");
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        if(str == null || str.equals("")){
            return new ArrayList();
        }
        String[] encodedList = str.split(",");
        List<String> decodedList = new ArrayList();
        for (String s : encodedList) {
            if (!s.equals(EMPTY)) {
                decodedList.add(new String(Base64.getDecoder().decode(s)));
            } else {
                decodedList.add("");
            }
        }
        return decodedList;
    }
}
