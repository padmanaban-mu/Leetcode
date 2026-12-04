class Solution {
    public List<Boolean> checkIfPrerequisite(int n, int[][] p, int[][] queries) {
        ArrayList<ArrayList<Integer>>graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int i[]:p){
            graph.get(i[0]).add(i[1]);
        }
        List<Boolean> ans=new ArrayList<>();
        for(int q[]:queries){
            ans.add(validPath(graph,q[0],q[1],n));
        }
        return ans;
    }
    public static boolean validPath(ArrayList<ArrayList<Integer>>graph,int start,int dest,int n){
        Queue<Integer>queue=new LinkedList<>();
        boolean visited[]=new boolean[n];
        queue.add(start);
        visited[start]=true;
        while(!queue.isEmpty()){
            int element=queue.poll();
            if(element==dest){
                return true;
            }
            for(int i:graph.get(element)){
                if(!visited[i]){
                    queue.add(i);
                    visited[i]=true;
                }
            }
        }
        return false;
    }
}
