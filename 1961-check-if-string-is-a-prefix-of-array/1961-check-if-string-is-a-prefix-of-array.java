class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String str : words) {
            sb.append(str);
            if(sb.length() < s.length()) continue;
            if(s.contains(sb.toString())) {
                return true;
            }
        }
        return false;
    }
}