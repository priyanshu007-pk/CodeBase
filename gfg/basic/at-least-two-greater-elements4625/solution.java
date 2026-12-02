class Solution {
    public ArrayList<Integer> findElements(int[] arr) {
        // code here
        ArrayList<Integer> list =new ArrayList<>();
        int h1 =Integer.MIN_VALUE;
        int h2 =Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>h1){
                h2=h1;
                h1=arr[i];
            }
            else if(arr[i]>h2){
                h2=arr[i];
            }
            
           
        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i] !=h1 && arr[i]!=h2){
                list.add(arr[i]);
            }
        }
        return list;
       
    }
}