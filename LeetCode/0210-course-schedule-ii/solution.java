class Solution {
    public int[] findOrder(int n, int[][] arr) {
        ArrayList<ArrayList<Integer>>graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int p[]:arr){
            graph.get(p[1]).add(p[0]);
        }
        int indegree[]=new int[n];
        for(int p[]:arr){
            indegree[p[0]]++;
        }
        ArrayList<Integer>ans=new ArrayList<>();
        Queue<Integer>queue=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                queue.add(i);
            }
        }
        while(!queue.isEmpty()){
            int num=queue.poll();
            ans.add(num);
            for(int i:graph.get(num)){
                indegree[i]--;
                if(indegree[i]==0){
                    queue.add(i);
                }
            }
        }
        if(ans.size()!=n){
            return new int[0];
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
