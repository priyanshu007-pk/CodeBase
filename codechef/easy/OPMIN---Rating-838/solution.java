class Solution {
    public int countNonMinimum(int[] nums) {
        int m = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < m) {
                m = nums[i];
            }
        }

        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > m) {
                count++;
            }
        }

        return count;
    }
}