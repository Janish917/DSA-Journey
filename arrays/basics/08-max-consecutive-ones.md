/*
 * Problem: Max Consecutive Ones
 * Source: Striver A2Z - Arrays - Easy
 * Pattern: Single pass, count a streak and reset when it breaks
 * Time: O(n) | Space: O(1)
 * Edge cases: array ends with 1s ([1,1,1]), all zeros ([0,0]), single element.
 * Mistakes made: compared the streak to the best only when a 0 appeared,
 *                so a streak at the end of the array was missed.
 * TODO: redo from scratch on 18 Dec.
 */
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int count = 0;
        int count1 = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                count++;
            }
            if (count1 < count) {
                count1 = count;
            }
            if (nums[i] == 0) {
                count = 0;
            }
        }
        max = count1;
        return max;
    }
}
