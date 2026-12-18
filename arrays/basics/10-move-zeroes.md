/*
 * Problem: Move Zeroes
 * Source: Striver A2Z - Arrays - Easy
 * Pattern: Two pointers, same direction (i reads, j marks where the next non-zero goes)
 * Time: O(n) | Space: O(1)
 * Edge cases: all zeros, no zeros, single element, zeros at the start.
 * Needed help: yes (first attempt moved a zero to the end and overwrote elements).
 * TODO: redo from scratch on 18 Dec.
 */
class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }
}
