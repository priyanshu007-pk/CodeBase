class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int dominant =0;
        if(n==1)return 1;
        for(int i=0;i<n;i++){
            if(i==0 && nums[i]>=nums[i+1] ){
                dominant++;
            }else if(i>0 && i<n-1 && 2 * nums[i] >= nums[i - 1] + nums[i + 1]){
                dominant++;
            }else if(i==n-1&& nums[i]>=nums[i-1]){
                dominant++;
            }
        }
        return dominant;
    }
}