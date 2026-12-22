class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int d=map.size()-k;
        if(d<=0){
            return 0;
        }
        int deletions=0;
        List<Integer>list=new ArrayList<>(map.values());
        Collections.sort(list);
        for(int i=0;i<d;i++){
          deletions+=list.get(i);
        }
        return deletions;
    }
}
