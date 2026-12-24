
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> adj = new ArrayList<>();

        
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        
        for (int i = 0; i < prerequisites.length; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            adj.get(v).add(u);
        }

    
        int[] indegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            for (int nei : adj.get(i)) {
                indegree[nei]++;
            }
        }

        
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        
        int cnt = 0;

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            cnt++;

            for (int nei : adj.get(curr)) {

                indegree[nei]--;

                if (indegree[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }

    
        return cnt == numCourses;
    }
}
