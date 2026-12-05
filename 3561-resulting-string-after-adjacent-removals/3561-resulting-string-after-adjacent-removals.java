class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0));

        int i = 1;
        while (!s.isEmpty() && i < s.length()) {
            if (!stack.isEmpty()) {
                int index1 = stack.peek() - 'a';
                int index2 = s.charAt(i) - 'a';

                if ((index1 + 1) % 26 == index2 || (index2 + 1) % 26 == index1) {
                    stack.pop();
                } else {
                    stack.push(s.charAt(i));
                }
            } else {
                stack.push(s.charAt(i));

            }
            i++;
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        return new String(sb.reverse());
    }
}