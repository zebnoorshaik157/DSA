class Solution {
    public int countComponents(int n, int[][] edges) {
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
        Queue<Integer> queue = new LinkedList<>();
        int cnt=0;
        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                cnt++;
                vis[i] = 1;
                queue.offer(i);
                while (!queue.isEmpty()) {
                    int curr = queue.poll();

                    for (int nei : adj.get(curr)) {
                        if (vis[nei] == 0) {
                            vis[nei] = 1;
                            queue.offer(nei);
                        }
                    }
                }
            }
        }
        return cnt;
    }
}
