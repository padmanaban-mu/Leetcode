class Solution {
    static class State{
        int row;
        int col;
        int rk;
        int distance;
        State(int row,int col,int rk,int distance){
            this.row=row;
            this.col=col;
            this.rk=rk;
            this.distance=distance;
        }
    }
    public int shortestPath(int[][] grid, int k) {
        int m=grid.length;
        int n=grid[0].length;
        boolean visited[][][]=new boolean[m][n][k+1];
        Queue<State>queue=new LinkedList<>();
        queue.add(new State(0,0,k,0));
        visited[0][0][k]=true;
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        while(!queue.isEmpty()){
            State current=queue.poll();
            int row=current.row;
            int col=current.col;
            int rem=current.rk;
            int dist=current.distance;
            if(row==m-1 &&col==n-1){
                return dist;
            }
            for(int i=0;i<4;i++){
                    int nr=row+dr[i];
                    int nc=col+dc[i];
                    if(nr<0 ||nc<0||nr>=m||nc>=n){
                        continue;
                    }
                    int rk=rem;
                    if(grid[nr][nc]==1){
                        rk--;
                    }
                    if(rk<0){
                        continue;
                    }
                    if(visited[nr][nc][rk]){
                        continue;
                    }
                    visited[nr][nc][rk]=true;
                    queue.add(new State(nr,nc,rk,dist+1));
            }
        }
        return -1;
    }
}
