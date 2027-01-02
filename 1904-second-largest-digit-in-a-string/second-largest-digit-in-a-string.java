class Solution {
    public int secondHighest(String s) {
        // two variable to store max and second max digit
        int second = -1;
        int max = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i); // storing each string in ch character
            if(Character.isDigit(ch)){ // check char is digit isDigit
                int digit = ch - '0'; // convert char to digit
                if(digit > max){
                    second = max;
                    max = digit;
                }else if(digit < max && digit > second){
                    second = digit;
                }
            }
        }
        return second;
    }
}