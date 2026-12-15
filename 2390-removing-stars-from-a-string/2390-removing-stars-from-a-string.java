class Solution {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<s.length(); i++){
            if(Character.isLetter(s.charAt(i))){
                stack.push(s.charAt(i));
            }else{
                if(!stack.isEmpty()) stack.pop();
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        } 

        return new String(sb.reverse());
    }
}