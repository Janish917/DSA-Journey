class Solution {
    public int secondLargestElement(int[] nums) {
    int  n = nums.length;
    int largest = nums[0];
    int sLargest = Integer.MIN_VALUE;
    for(int i =0; i<n; i++){
        if(nums[i]>largest){
            largest = nums[i];
        }
    }
      for(int i =0; i<n; i++){
          if(sLargest<nums[i] && nums[i] < largest){
            sLargest = nums[i];
        }
    }
    if(sLargest == Integer.MIN_VALUE){
            return -1;
        }
    return sLargest;
    }
}
