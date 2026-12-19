/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null)
            return null;

        HashMap<Node, Node> mp = new HashMap<>();

        Queue<Node> queue = new LinkedList<>();

        Node cloned = new Node(node.val);

        mp.put(node, cloned);
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            Node clonedNode = mp.get(curr);

            for (Node nei : curr.neighbors) {
                if (!mp.containsKey(nei)) {
                    Node clonednei = new Node(nei.val);

                    mp.put(nei, clonednei);
                    queue.offer(nei);
                }
                clonedNode.neighbors.add(mp.get(nei));
            }
        }

        return mp.get(node);
    }
}