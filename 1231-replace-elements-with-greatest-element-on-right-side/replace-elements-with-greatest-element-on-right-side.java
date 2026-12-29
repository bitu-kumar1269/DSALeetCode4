class Solution {
    public int[] replaceElements(int[] nums) {
        int n = nums.length;
        int max = -1;

        for(int i=n-1; i>=0; i--){
            if(nums[i] > max){
                int temp = nums[i];
                nums[i] = max;
                max = temp;
            }else{
                nums[i] = max;
            }
        }
        return nums;
    }
}