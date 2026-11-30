class Solution {
    public int findMirrorException(int[] nums) {
        

        for(int i =0;i<nums.length;i++){
         int no =nums[i];
         int rev =0;
         while(no>0){
            rev = rev*10 + no%10;
            no =no/10;        
         }
        boolean found = false;
            for(int j = 0; j < nums.length; j++) {
                if(rev == nums[j]) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                return nums[i];
            }
        }

        return -1;
    }
}