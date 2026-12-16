class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) return "";
        else if(strs.length == 1) return strs[0];

        StringBuilder sb = new StringBuilder();

        for(int i =0; i<strs[0].length(); i++){
            char ch = strs[0].charAt(i);
            boolean contains = true;
            for(int j = 1; j<strs.length; j++){
                if(i>=strs[j].length() || strs[j].charAt(i) != ch){
                    contains = false;
                    break;
                }
            }

            if(contains) sb.append(ch);
            else break;
        }
        return new String(sb);
    }
}