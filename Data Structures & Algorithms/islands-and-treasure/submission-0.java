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
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> queue = new LinkedList<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    queue.offer(new Pair(i, j));
                }
            }
        }
        while (!queue.isEmpty()) {
            Pair curr = queue.poll();
            int row = curr.row;
            int col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newrow = row + dr[i];
                int newcol = col + dc[i];

                if ( isValid(newrow, newcol,n,m) && grid[newrow][newcol] != -1
                    && grid[newrow][newcol] == Integer.MAX_VALUE) {
                    grid[newrow][newcol] = grid[row][col] + 1;
                    queue.offer(new Pair(newrow, newcol));
                }
            }
        }
    }
}
