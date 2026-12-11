class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m=isWater.length;
        int n=isWater[0].length;
        Queue<int[]>queue=new LinkedList<>();
        int distance[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(distance[i],-1);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(isWater[i][j]==1){
                    queue.add(new int[]{i,j});
                    distance[i][j]=0;
                }
            }
        }
        while(!queue.isEmpty()){
            int current[]=queue.poll();
            int i=current[0];
            int j=current[1];
            if(i+1<m&&distance[i+1][j]==-1){
                distance[i+1][j]=distance[i][j]+1;
                queue.add(new int[]{i+1,j});
            }
            if(j+1<n&&distance[i][j+1]==-1){
                distance[i][j+1]=distance[i][j]+1;
                queue.add(new int[]{i,j+1});
            }
            if(i-1>=0&&distance[i-1][j]==-1){
                distance[i-1][j]=distance[i][j]+1;
                queue.add(new int[]{i-1,j});
            }
            if(j-1>=0&&distance[i][j-1]==-1){
                distance[i][j-1]=distance[i][j]+1;
                queue.add(new int[]{i,j-1});
            }
        }
        return distance;
    }
}
