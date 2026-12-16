class MyDSU {
    // define your DSU
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    public MyDSU(int n) {
        // code here
        for(int i = 0; i < n; i++){
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int find(int x) {
        // code here
        if(x == parent.get(x)){
            return x;
        }
        int ulp = find(parent.get(x));
        parent.set(x, ulp);
        return parent.get(x);
    }


    public void unionSet(int x, int y) {
        // code here
        int ulp_u = find(x);
        int ulp_v = find(y);
        if(ulp_u == ulp_v) return;
        if(size.get(ulp_u) < size.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_v) + size.get(ulp_u));
        }
        else{
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }
};
class Edge implements Comparable<Edge>{
    int src, dest, weight;
    Edge(int src, int dest, int wt){
        this.src  = src;
        this.dest = dest;
        this.weight = wt;
    }
    public int compareTo(Edge compareEdge){
        return Integer.compare(this.weight, compareEdge.weight);
    }
}
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        List<Edge> edges = new ArrayList<>();
        for(int i = 0; i < V; i++){
            for(int j = 0; j < adj.get(i).size(); j++){
                int adjNode = adj.get(i).get(j).get(0);
                int wt = adj.get(i).get(j).get(1);
        
                Edge temp = new Edge(i, adjNode, wt);
                edges.add(temp);
            }
        }
        MyDSU ds = new MyDSU(V);
        Collections.sort(edges);
        int mstWt = 0;
        for(int i = 0; i < edges.size(); i++){
            int wt = edges.get(i).weight;
            int u = edges.get(i).src;
            int v = edges.get(i).dest;
            
            if(ds.find(u) != ds.find(v)){
                mstWt += wt;
                ds.unionSet(u, v);
            }
        }
        return mstWt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna