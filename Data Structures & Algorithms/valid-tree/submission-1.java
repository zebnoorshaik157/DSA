private class Pair {
    int node;
    int parent;
    Pair(int node, int parent) {
        this.node = node;
        this.parent = parent;
    }
}
class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1)
            return false;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] vis = new int[n];

        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(0, -1));
        vis[0] = 1;

        int cnt = 0;

        while (!queue.isEmpty()) {
            Pair curr = queue.poll();
            int node = curr.node;
            int parent = curr.parent;

            cnt++;

            for (int nei : adj.get(node)) {
                if (nei == parent)
                    continue;

                if (vis[nei] == 1)
                    return false;

                vis[nei] = 1;
                queue.offer(new Pair(nei, node));
            }
        }
        return cnt == n;
    }
}
