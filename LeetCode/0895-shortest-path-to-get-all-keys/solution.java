class Solution {
    static class State{
        int row;
        int col;
        int distance;
        int mask;
        State(int row,int col,int distance,int mask){
            this.row=row;
            this.col=col;
            this.distance=distance;
            this.mask=mask;
        }
    }
    public int shortestPathAllKeys(String[] grid) {
        int m=grid.length;
        int n=grid[0].length();
       char arr[][]=new char[m][n];
       int srcx=0;
       int srcy=0;
       int keys=0;
       HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=grid[i].charAt(j);
                if(arr[i][j]=='@'){
                    srcx=i;
                    srcy=j;
                }
                if(arr[i][j]>='a' && arr[i][j]<='z'){
                    map.put(arr[i][j],map.size());
                    keys++;
                }
            }
        }
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        boolean visited[][][]=new boolean[m][n][1<<keys];
        int target=(1<<keys)-1;
       Queue<State>queue=new LinkedList<>();
       queue.add(new State(srcx,srcy,0,0));
       visited[srcx][srcy][0]=true;
       while(!queue.isEmpty()){
        State current=queue.poll();
        int row=current.row;
        int col=current.col;
        int distance=current.distance;
        int mask=current.mask;
        if(mask==target){
            return distance;
        }
        for(int i=0;i<4;i++){
            
                int nr=row+dr[i];
                int nc=col+dc[i];
                if(nr<0||nc<0||nr>=m||nc>=n){
                    continue;
                }
                char cell=arr[nr][nc];
                if(cell=='#'){
                 continue;
                }
                int newmask=mask;
                if(Character.isUpperCase(cell)){
                    char key=Character.toLowerCase(cell);
                    int index=map.get(key);
                     if((newmask& (1<<index))==0){
                        continue;
                    }
                }
                   
                    if(Character.isLowerCase(cell)){
                        int index=map.get(cell);
                        newmask=newmask|(1<<index);
                    }
                    if(visited[nr][nc][newmask]){
                        continue;
                    }
                    visited[nr][nc][newmask]=true;
                    queue.add(new State(nr,nc,distance+1,newmask));
                
            }
        }
        return -1;
    }
}
