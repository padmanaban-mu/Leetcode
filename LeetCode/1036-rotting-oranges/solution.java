class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]>queue=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    queue.add(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int minutes=0;
        while(fresh>0&&!queue.isEmpty()){
            int size=queue.size();
            for(int k=0;k<size;k++){
                int current[]=queue.poll();
                int i=current[0];
                int j=current[1];
                if(i+1<m && grid[i+1][j]==1){
                    fresh--;
                    grid[i+1][j]=2;
                    queue.add(new int[]{i+1,j});
                }
                if(j+1<n && grid[i][j+1]==1){
                    fresh--;
                    grid[i][j+1]=2;
                    queue.add(new int[]{i,j+1});
                }
                if(i-1>=0 && grid[i-1][j]==1){
                    fresh--;
                    grid[i-1][j]=2;
                    queue.add(new int[]{i-1,j});
                }
                if(j-1>=0 && grid[i][j-1]==1){
                    fresh--;
                    grid[i][j-1]=2;
                    queue.add(new int[]{i,j-1});
                }
            }
            minutes++;
        }
        return (fresh==0)?minutes:-1;
    }
}
