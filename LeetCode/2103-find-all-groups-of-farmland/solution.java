class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        Queue<int[]>queue=new LinkedList<>();
        List<int[]>result=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    queue.add(new int[]{i,j});
                    land[i][j]=0;
                    int minRow=i;
                    int minCol=j;
                    int maxRow=i;
                    int maxCol=j;
                    while(!queue.isEmpty()){
                        int current[]=queue.poll();
                        int row=current[0];
                        int col=current[1];
                        minRow=Math.min(minRow,row);
                        minCol=Math.min(minCol,col);
                        maxRow=Math.max(maxRow,row);
                        maxCol=Math.max(maxCol,col);
                        for(int k=0;k<4;k++){
                            int nr=dr[k]+row;
                            int nc=dc[k]+col;
                            if(nr>=m||nc>=n||nr<0||nc<0||land[nr][nc]==0){
                                continue;
                            }
                            queue.add(new int[]{nr,nc});
                            land[nr][nc]=0;
                        }
                    }
                    result.add(new int[]{minRow,minCol,maxRow,maxCol});
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
