class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer>list=new ArrayList<>();
        for(int i:bulbs){
            if(!list.contains(i)){
                list.add(i);
            }
            else{
            list.remove(Integer.valueOf(i));
            }
        }
    return list;
        
    }
}
