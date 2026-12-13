class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i<s.length(); i++){
            if(i%2 == 0){
                sb.append(s.charAt(i));
            }else{
                int n = s.charAt(i) - '0';
                char ch = (char)(s.charAt(i-1) + n);
                sb.append(ch);
            }
        }

        return new String(sb);
    }
}