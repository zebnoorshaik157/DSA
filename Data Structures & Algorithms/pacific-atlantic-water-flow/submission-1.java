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
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        boolean[][] pac = new boolean[n][m];

        boolean[][] atl = new boolean[n][m];

        Queue<Pair> poq = new LinkedList<>();

        Queue<Pair> aoq = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            poq.offer(new Pair(0, i));
            pac[0][i] = true;

            aoq.offer(new Pair(n - 1, i));
            atl[n - 1][i] = true;
        }

        for (int i = 0; i < n; i++) {
            if (pac[i][0] == false) {
                pac[i][0] = true;
                poq.offer(new Pair(i, 0));
            }

            if (atl[i][m - 1] == false) {
                atl[i][m - 1] = true;
                aoq.offer(new Pair(i, m - 1));
            }
        }

        while (!poq.isEmpty()) {
            Pair curr = poq.poll();

            int row = curr.row;
            int col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newrow = row + dr[i];
                int newcol = col + dc[i];

                if (isValid(newrow, newcol, n, m) && heights[newrow][newcol] >= heights[row][col] && pac[newrow][newcol]==false) {
                    pac[newrow][newcol] = true;
                    poq.offer(new Pair(newrow, newcol));
                }
            }
        }

        while (!aoq.isEmpty()) {
            Pair curr = aoq.poll();
            int row = curr.row;
            int col = curr.col;

            for (int i = 0; i < 4; i++) {
                int newrow = row + dr[i];
                int newcol = col + dc[i];

                if (isValid(newrow, newcol,n,m) && heights[newrow][newcol] >= heights[row][col] && atl[newrow][newcol]==false) {
                    aoq.offer(new Pair(newrow, newcol));
                    atl[newrow][newcol] = true;
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if(pac[i][j]== true && atl[i][j]==true) {
                ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;
    }
}
