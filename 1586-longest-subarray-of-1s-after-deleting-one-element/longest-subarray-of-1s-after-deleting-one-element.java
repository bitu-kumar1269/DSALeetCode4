class Solution {
    public int longestSubarray(int[] nums) {
        int i=0, j= 0;
        int last_zero_index = -1;
        
        int maxlength = 0;

        while(j < nums.length){
            if(nums[j] == 0){
                i = last_zero_index +1;
                last_zero_index = j;
            }
            maxlength = Math.max(maxlength, j-i);
            j++;
        }
        
        return maxlength;
    }
}