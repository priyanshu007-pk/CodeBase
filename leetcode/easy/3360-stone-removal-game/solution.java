class Solution {
    public boolean canAliceWin(int n) {
        int count =0;

        for(int i=10;i>0;i--){
            if(i<=n){
                count++;
                n=n-i;
            }else if(n==0)
                {
                break;
            }else{
                break;
            }
        }
        if(count %2 ==0){
            return false;
        }else{
            return true;
        }
    }
}