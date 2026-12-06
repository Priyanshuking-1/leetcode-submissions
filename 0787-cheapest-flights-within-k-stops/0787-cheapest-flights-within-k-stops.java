class pair{
    int first, second;
    public pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}
class tuple{
    int first, second, third;
    public tuple(int first, int second, int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<pair>> adj = new ArrayList<>();
        for(int i = 0; i< n; i++){
            adj.add(new ArrayList<>());
        }
        int m = flights.length;
        for(int i = 0; i< m; i++){
            adj.get(flights[i][0]).add(new pair(flights[i][1], flights[i][2]));
        }
        Queue<tuple> q = new LinkedList<>();
        q.add(new tuple(0, src, 0));
        int[] dist = new int[n];
        for(int i =0; i< n; i++){
            dist[i] = (int)(1e9);
        }
        dist[src] = 0;
        while(!q.isEmpty()){
            tuple it = q.poll();
            int stops = it.first;
            int node = it.second;
            int cost = it.third;
            if(stops > k) continue;

            for(pair iter : adj.get(node)){
                int adjNode = iter.first;
                int edW = iter.second;

                if(cost + edW < dist[adjNode] && stops <= k){
                    dist[adjNode] = cost + edW;
                    q.add(new tuple(stops + 1, adjNode, cost + edW));
                }
            }
        }
        if(dist[dst] == (int)(1e9)) return -1;
        return dist[dst];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna