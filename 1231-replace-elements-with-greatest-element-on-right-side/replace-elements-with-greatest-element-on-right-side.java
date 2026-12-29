class Solution {
    public int[] replaceElements(int[] nums) {
        int n = nums.length;
        int max = -1;

        for(int i=n-1; i>=0; i--){
            int element = nums[i];
            nums[i] = max;
            max = Math.max(max, element);
        }
        return nums;
    }
}