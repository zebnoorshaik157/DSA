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
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int time = 0;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Queue<Pair> queue = new LinkedList<>();
        int fresh = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new Pair(i, j));
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (fresh > 0 && !queue.isEmpty()) {
            int size = queue.size();
            boolean rotten = false;
            for (int i = 0; i < size; i++) {
                Pair curr = queue.poll();
                int row = curr.row;
                int col = curr.col;

                for (int k = 0; k < 4; k++) {
                    int newrow = row + dr[k];
                    int newcol = col + dc[k];

                    if (isValid(newrow, newcol, n, m) && grid[newrow][newcol] == 1
                        && grid[newrow][newcol] != 0) {
                        grid[newrow][newcol] = 2;
                        queue.offer(new Pair(newrow, newcol));
                        fresh--;
                    }
                }
            }
            time++;
        }
        return fresh == 0 ? time : -1;
    }
}
