class Solution {
    public String convert(String s, int numRows) {
        char[] chars = new char[s.length()];
        int n = numRows;
        int charIndex = 0;

        for (int i = 0; i < n; i++) {
            if (numRows == 1 || numRows >= s.length()) {
                return s;
            }
            int index = i;
            if (i == 0 || i == n - 1) {
                while (index < s.length() && charIndex < chars.length) {
                    chars[charIndex++] = s.charAt(index);
                    index += (2 * n) - 2;
                }
            } else {
                int m = 1;
                while (index < s.length() && charIndex < chars.length) {
                    if (m % 2 != 0) {
                        chars[charIndex++] = s.charAt(index);
                        index += (2 * (n - i - 1));
                    } else {
                        chars[charIndex++] = s.charAt(index);
                        index += (2 * i);
                    }
                    m++;
                }
            }
        }
        return new String(chars);
    }
}