class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for(String str:words){
            if(!s.startsWith(str, i)) return false;
            i+=str.length();
            if(i==s.length()) return true;
        }

        return false;
    }
}