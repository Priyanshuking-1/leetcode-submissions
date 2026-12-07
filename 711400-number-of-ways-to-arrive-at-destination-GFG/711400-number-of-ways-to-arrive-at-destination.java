class Pair{
    long first;
    int second;
    public Pair(long first, int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public int countPaths(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n = adj.size();
        PriorityQueue<Pair> pq = new PriorityQueue<>((x, y) -> Long.compare(x.first, y.first));
        int[] dist = new int[n];
        int[] ways = new int[n];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        dist[0] = 0;
        ways[0] = 1;
        pq.add(new Pair(0, 0));
        int mod = (int)(1e9 + 7);
        while(pq.size() != 0){
            Pair curr = pq.poll();
            long dis = curr.first;
            int node = curr.second;
            if(dis > dist[node]) continue;
            for(ArrayList<Integer> it : adj.get(node)){
                int adjNode = it.get(0);
                int edW = it.get(1);
                long newDist = dis + edW;
                if(newDist < dist[adjNode]){
                    dist[adjNode] = (int)newDist;
                    pq.add(new Pair(newDist, adjNode));
                    ways[adjNode] = ways[node];
                }
                else if(newDist == dist[adjNode]){
                    ways[adjNode] = (ways[adjNode] + ways[node]) % mod;
                }
            }
        }
        return ways[n-1] % mod;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna