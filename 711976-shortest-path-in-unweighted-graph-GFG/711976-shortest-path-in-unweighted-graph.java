class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        int n = adj.size();
        int[] dist = new int[n];
        for(int i =0; i < n; i++) dist[i] = (int)1e9;
        dist[src] = 0;
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int it : adj.get(node)){
                if(dist[node] + 1 < dist[it]){
                    dist[it] = dist[node] + 1;
                    q.add(it);
                }
            }
        }
        if(dist[dest] == (int)1e9){
            return -1;
        } 
        return dist[dest];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna