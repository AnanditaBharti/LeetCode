class Solution {
    public boolean check(int[] nums) {
        boolean rotate = false;
        for(int i = 1; i < nums.length; i++){
            if(nums[i - 1] <= nums[i]){
                if(rotate && nums[i] > nums[0])
                    return false;
            }
            else{
                if(rotate)
                    return false;
                rotate = true;
                if(nums[i] > nums[0])
                    return false;
            }
        }
        return true;
    }
}