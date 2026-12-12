class Solution {
    public long maxProduct(int[] nums) {
        long min =Integer.MAX_VALUE;
        long min2 = Integer.MIN_VALUE;
        long max =Integer.MIN_VALUE;
        long max2 =Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]<min){
                min2 =min;
                min =nums[i];
                
            }else if (nums[i] < min2) {
                min2 = nums[i];
            }
             if(nums[i]>max){
                max2 =max;
                max =nums[i];
                
            }else if (nums[i] > max2) {
                max2 = nums[i];
            }
        }
        long ans=Math.max(Math.abs(min*min2),Math.max(Math.abs(max*max2),Math.abs(max*min)));
        return ans*100000;


    }
}