private class Pair {
    int row;
    int col;
    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
class Solution {
    private boolean isValid(int row, int col, int n, int m) {
        if (row < 0 || row >= n)
            return false;
        if (col < 0 || col >= m)
            return false;

        return true;
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int cnt = 0;
        char[][] vis = new char[n][m];
        Queue<Pair> queue = new LinkedList<>();
        int dr[] = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (vis[i][j] == '\u0000' && grid[i][j] == '1') {
                    vis[i][j] = 1;
                    cnt++;

                    queue.offer(new Pair(i, j));
                }

                while (!queue.isEmpty()) {
                    Pair curr = queue.poll();

                    int row = curr.row;
                    int col = curr.col;

                    for (int k = 0; k < 4; k++) {
                        int newrow = row + dr[k];
                        int newcol = col + dc[k];

                        if (isValid(newrow, newcol, n, m) && vis[newrow][newcol] == '\u0000'
                            && grid[newrow][newcol] == '1') {
                            vis[newrow][newcol] = '1';
                            queue.offer(new Pair(newrow, newcol));
                        }
                    }
                }
            }
        }
        return cnt;
    }
}
