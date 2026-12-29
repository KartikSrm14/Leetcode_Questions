class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length <= 2){
            return nums.length;
        }
        int off = 1;
        int cm = 2;
        int k = 2;
        while(cm<nums.length){
            if(nums[cm] != nums[off-1]){
                nums[off+1] = nums[cm];
                k++;
                off++;
            }
            cm++;
        }
        return k;
    }
}