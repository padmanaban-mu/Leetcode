class Solution {
    static class State{
        int node;
        int mask;
        int distance;
        State(int node,int mask,int distance){
            this.node=node;
            this.mask=mask;
            this.distance=distance;
        }
    }
    public int shortestPathLength(int[][] graph) {
        int n=graph.length;     
        if(n==0){
            return 0;
        }
        int target=(1<<n)-1;
        boolean visited[][]=new boolean[n][1<<n];
        Queue<State>queue=new LinkedList<>();
        for(int i=0;i<n;i++){
            int mask=1<<i;
            queue.add(new State(i,mask,0));
            visited[i][mask]=true;
        }
        while(!queue.isEmpty()){
            State current=queue.poll();
            int node=current.node;
            int mask=current.mask;
            int dist=current.distance;
            if(mask==target){
                return dist;
            }
            for(int i:graph[node]){
                int newMask=mask|(1<<i);
                if(!visited[i][newMask]){
                    visited[i][newMask]=true;
                    queue.add(new State(i,newMask,dist+1));
                }
            }
        }
        return -1;
}
}
