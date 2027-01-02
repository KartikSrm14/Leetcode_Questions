class Solution {
    public int[] sortedSquares(int[] nums) {

    ArrayList<Integer> pos = new ArrayList<>();
    ArrayList<Integer> neg = new ArrayList<>();
    for(int i=0; i<nums.length; i++){
        if(nums[i] >= 0){
            pos.add(nums[i] * nums[i]);
        }
        else{
            neg.add(nums[i] * nums[i]);        }
    }
      Collections.reverse(neg);

    if(neg.size() == 0){
        for(int i=0; i<nums.length; i++){
            nums[i] = nums[i] * nums[i];
        }
        return nums;
    }
    else if(pos.size() == 0){
        for(int i=0; i<nums.length; i++){
            nums[i] = nums[i] * nums[i];
        }
    int k = 0;
    int l = nums.length - 1;

    while (k < l) {
        int temp = nums[k];
        nums[k] = nums[l];
        nums[l] = temp;

        k++;
        l--;
    }
        return nums; 
    }



    int i=0;
    int j=0;
    int idx=0;
    int[] res = new int[pos.size() + neg.size()];
    while(i<pos.size() && j<neg.size()){
        if(pos.get(i) <= neg.get(j)){
            res[idx] = pos.get(i);
            i++;
            idx++;
        }
        else{
            res[idx] = neg.get(j);
            j++;
            idx++;
        }
    }

    while(j<neg.size()){
        res[idx] = neg.get(j);
        j++;
        idx++;
    }
    while(i<pos.size()){
        res[idx] = pos.get(i);
        i++;
        idx++;
    }
    return res;

    }
}