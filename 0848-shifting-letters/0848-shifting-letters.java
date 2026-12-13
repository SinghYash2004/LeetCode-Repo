class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        long total = 0;
        int n = s.length();
        for(int num:shifts){
            total+=num;
        }

        StringBuilder sb = new StringBuilder();

        for(int i =0; i<n; i++){
            long shift = total % 26;
            sb.append(shiftChar(s.charAt(i), shift));
            total -= shifts[i];
        }

        return new String(sb);
    }

    public char shiftChar(char ch, long x){
        char c = (char)('a' + (ch - 'a' + x) % 26);
        return c;
    }
}