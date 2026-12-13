class Pair{
    int node;
    int distance;
    public Pair(int distance, int node){
        this.distance = distance;
        this.node = node;
    }
}
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int V = adj.size();
        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> x.distance - y.distance);
        int[] vis = new int[V];
        pq.add(new Pair(0, 0));
        int sum = 0;
        while(pq.size() > 0){
            int weight = pq.peek().distance;
            int node = pq.peek().node;
            pq.remove();
            if(vis[node] == 1) continue;
            vis[node] = 1;
            sum += weight;
            
            for(int i = 0; i < adj.get(node).size(); i++){
                int edW = adj.get(node).get(i).get(1);
                int adjNode = adj.get(node).get(i).get(0);
                if(vis[adjNode] == 0){
                    pq.add(new Pair(edW, adjNode));
                }
            }
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna