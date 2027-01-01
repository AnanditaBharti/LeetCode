class Solution {
    void quickSort(int start, int end, int[] nums){
        
    }
    void mergeSort(int[] nums, int start, int end){
        if(start >= end)
            return;
        int mid = (start + end) / 2;
        mergeSort(nums, start, mid);
        mergeSort(nums, mid + 1, end);
        merge(nums, start, end, mid);
        // System.out.print(start1 + ", " + end + " : ");
        // Arrays.stream(Arrays.copyOfRange(nums, start, end)).forEach(System.out::print);
        // System.out.println();
    }
    void merge(int[] nums, int start, int end, int mid){
        if(nums[mid] < nums[mid + 1])
            return;
        int[] tempArr = new int[end - start + 1];
        int p1 = start;
        int p2 = mid + 1;
        int index = 0;
        while(p1 <= mid && p2 <= end){
            if(nums[p1] <= nums[p2]){
                tempArr[index ++] = nums[p1 ++];
            }
            else{
                tempArr[index ++] = nums[p2 ++];
            }
        }
        while(p1 <= mid){
            tempArr[index ++] = nums[p1 ++];
        }
        while(p2 <= end){
            tempArr[index ++] = nums[p2 ++];
        }
        for(int i = 0; i < tempArr.length; i ++){
            // System.out.println("start = " + start + ", i = " + i);
            nums[start ++] = tempArr[i];
        }
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }
}