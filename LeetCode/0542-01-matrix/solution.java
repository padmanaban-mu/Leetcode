class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m=mat.length;
        int n=mat[0].length;
        int distance[][]=new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(distance[i],-1);
        }
        Queue<int[]>queue=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    queue.add(new int[]{i,j});
                    distance[i][j]=0;
                }
            }

        }
        while(!queue.isEmpty()){
            int size=queue.size();
            for(int k=0;k<size;k++){
                int current[]=queue.poll();
                int i=current[0];
                int j=current[1];
                if(i+1<m &&distance[i+1][j]==-1){
                    distance[i+1][j]=distance[i][j]+1;
                    queue.add(new int[]{i+1,j});
                }
                if(j+1<n &&distance[i][j+1]==-1){
                    distance[i][j+1]=distance[i][j]+1;
                    queue.add(new int[]{i,j+1});
                }
                if(i-1>=0 &&distance[i-1][j]==-1){
                    distance[i-1][j]=distance[i][j]+1;
                    queue.add(new int[]{i-1,j});
                }
                if(j-1>=0 &&distance[i][j-1]==-1){
                    distance[i][j-1]=distance[i][j]+1;
                    queue.add(new int[]{i,j-1});
                }
            }
        }
        return distance;
    }
}
