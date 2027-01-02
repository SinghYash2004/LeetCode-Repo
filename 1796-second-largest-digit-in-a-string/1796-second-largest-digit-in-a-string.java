class Solution {
    public int secondHighest(String s) {
        int num1 = -1;
        int num2 = -1;

        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch-'0';
                if(num>num1){
                    num2 = num1;
                    num1 = num;
                }else if(num<num1 && num>num2){
                    num2 = num;
                }
            }
        }

        return num2;
    }
}