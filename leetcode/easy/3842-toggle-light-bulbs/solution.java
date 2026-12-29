class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ar = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(ar.contains(bulbs.get(i))){
                ar.remove(bulbs.get(i));
            }else{
                ar.add(bulbs.get(i));
            }
        } 
        Collections.sort(ar);
        return ar;
    }
}