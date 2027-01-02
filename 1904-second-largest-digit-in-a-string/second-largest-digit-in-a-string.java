class Solution {
    public int secondHighest(String s) {
        int second = -1;
        int max = -1;
        for(int i=0; i<s.length(); i++){
            int digit = Character.digit(s.charAt(i), 10);
            if(digit == -1){
                continue;
            }
            if(digit > max){
                second = max;
                max = digit;
            }else if(digit < max && digit > second){
                second = digit;
            }
        }
        return second;
    }
}