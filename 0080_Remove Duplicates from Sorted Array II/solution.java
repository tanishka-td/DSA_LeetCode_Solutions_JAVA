class Solution {
    public int removeDuplicates(int[] nums) {
        int ans = 0;
        for (int i=0; i<nums.length; i++) {
            if (ans<2 || nums[i]>nums[ans-2]){
                nums[ans++] = nums[i];
            }
        }
        return ans;
    }
}