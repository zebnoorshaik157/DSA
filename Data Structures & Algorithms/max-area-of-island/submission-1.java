private class Pair {
    int row;
    int col;
    Pair(int row,int col) {
        this.row=row;
        this.col=col;
    }
}
class Solution {
    private boolean isValid(int row,int col,int n,int m) {
        if(row < 0 || row >=n ) return false;
        if(col < 0 || col >=m) return false;

        return true;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] vis=new int[n][m];
        int area=0;
        int maxArea=0;
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        Queue<Pair> queue=new LinkedList<>();

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {

                if(vis[i][j]==0 && grid[i][j]==1) {
                    vis[i][j]=1;
                    queue.offer(new Pair(i,j));
                    area=1;

                }

                while(!queue.isEmpty()) {
                    Pair curr=queue.poll();
                    int row=curr.row;
                    int col=curr.col;

                    for(int k=0;k<4;k++) {
                        int newrow=row+dr[k];
                        int newcol=col+dc[k];

                        if(isValid(newrow,newcol,n,m) && vis[newrow][newcol]==0 && grid[newrow][newcol]==1) {
                            vis[newrow][newcol]=1;
                            area++;
                            queue.offer(new Pair(newrow,newcol));
                        }
                    }
                }
                maxArea=Math.max(maxArea,area); 
            }
        }
        return maxArea;
    }
}
