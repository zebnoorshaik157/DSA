private class Pair {
    int row;
    int col;
    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
class Solution {
    private boolean isValid(int i, int j, int n, int m) {
        if (i < 0 || i >= n)
            return false;
        if (j < 0 || j >= m)
            return false;

        return true;
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int[][] vis = new int[n][m];
        Queue<Pair> queue = new LinkedList<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < m; i++) {
            // top
            if (board[0][i] == 'O') {
                vis[0][i] = 1;
                queue.offer(new Pair(0, i));
            }

            // bottom
            if (board[n - 1][i] == 'O') {
                vis[n - 1][i] = 1;
                queue.offer(new Pair(n - 1, i));
            }
        }

        for (int i = 0; i < n; i++) {
            // left

            if (board[i][0] == 'O') {
                vis[i][0] = 1;
                queue.offer(new Pair(i, 0));
            }

            // right

            if (board[i][m - 1] == 'O') {
                vis[i][m - 1] = 1;
                queue.offer(new Pair(i, m - 1));
            }
        }

        while (!queue.isEmpty()) {
            Pair curr = queue.poll();
            int row = curr.row;
            int col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newrow = row + dr[i];
                int newcol = col + dc[i];

                if (isValid(newrow, newcol, n, m) && vis[newrow][newcol] == 0
                    && board[newrow][newcol] == 'O') {
                    vis[newrow][newcol] = 1;
                    queue.offer(new Pair(newrow, newcol));
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == 'O' && vis[i][j] == 0) {
                    board[i][j] = 'X';
                }
            }
        }
    }
}
