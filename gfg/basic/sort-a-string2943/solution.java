class Solution {
    public String sortString(String s) {
        // code here
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        String s1 = new String(arr);
        return s1;
    }
}