class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        int j = 0;
        int total = 0;
        for(int i = 0; i<words.length; i++){
            sb.append(words[i]);
            total += words[i].length();
            if(j==s.length()) break;

            if(s.length() < sb.length()){
                return false;
            }

            int k = 0;
            while(k<words[i].length() && j<sb.length()){
                if(s.charAt(j++) != words[i].charAt(k++)){
                    return false;
                }
            }
        }

        return total>=s.length();
    }
}