class Solution {
    public int minMergedInteger(int[] nums) {
        int n=nums.length;
        int ans =Integer.MAX_VALUE;
        for (int i = 0; i < n; i += 2) {
            int a = Integer.parseInt( nums[i] + "" + nums[i + 1]);
         ans =Math.min(ans,a);
        }

     return ans;
    }
}