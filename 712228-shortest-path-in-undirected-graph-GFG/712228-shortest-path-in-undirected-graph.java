class Pair{
    int first;
    int second;
    public Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges, int src, int dest) {
        // code here
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i <= V; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++){
            adj.get(edges[i][0]).add(new Pair(edges[i][1], edges[i][2]));
            adj.get(edges[i][1]).add(new Pair(edges[i][0], edges[i][2]));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x, y) -> Integer.compare(x.first, y.first));
        
        int[] distance = new int[V+1];
        int[] parent = new int[V+1];
        
        Arrays.fill(distance, (int) 1e9);
        
        for(int i = 1; i <= V; i++){
            parent[i] = i;
        }
        
        distance[src] = 0;
        pq.add(new Pair(0, src));
        while(pq.size() != 0){
            Pair it = pq.poll();
            int node = it.second;
            int dis = it.first;
            if (dis > distance[node]) continue;
            
            for(Pair iter : adj.get(node)){
                int adjNode = iter.first;
                int edw = iter.second;
                if(dis + edw < distance[adjNode]){
                    distance[adjNode] = dis + edw;
                    pq.add(new Pair(distance[adjNode], adjNode));
                    parent[adjNode] = node;
                }
            }
        }
        ArrayList<Integer> path = new ArrayList<>();
        if(distance[dest] == (int)1e9){
            path.add(-1);
            return path;
        }
        
        int node = dest;
        
        while(parent[node] != node){
            path.add(node);
            node = parent[node];
        }
        path.add(src);
        Collections.reverse(path);
        return path;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna