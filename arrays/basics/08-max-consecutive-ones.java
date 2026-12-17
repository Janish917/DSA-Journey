class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int count = 0;
        int count1 = 0;
        int max = 0;
        for(int i = 0; i<n; i++){
            if(nums[i] == 1){
                count++;
            } 
            if(count1<count){
                    count1 = count;
                }
            if(nums[i] == 0){
                count = 0;
            }
        }
         max = count1;
        return max;
    }
}
