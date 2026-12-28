class Solution {
    public int removeDuplicates(int[] nums) {
        int off = 0;
        int cm = 1;
        int uni = 1;
        while(cm<nums.length){
            if(nums[cm] == nums[cm-1]){
                cm++;
            }
            else{
                nums[off+1] = nums[cm];
                uni++;
                off++;
                cm++;
            }
        }
        return uni;
    }
}