class MyDSU {
    // define your DSU
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();
    public MyDSU(int n) {
        // code here
        for(int i = 0; i < n; i++){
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
}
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
    static int kruskalsMST(int V, int[][] edges) {
        
        List<Edge> edgeList = new ArrayList<>();
        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            edgeList.add(new Edge(u, v, wt));
        }
        MyDSU ds = new MyDSU(V);
        Collections.sort(edgeList);
        int mstWt = 0;
        int cnt = 0;
        for(int i = 0; i < edgeList.size(); i++){
            int wt = edgeList.get(i).weight;
            int u = edgeList.get(i).src;
            int v = edgeList.get(i).dest;

            if(ds.find(u) != ds.find(v)){
                mstWt += wt;
                ds.unionSet(u, v);
                cnt++;
                
                if(cnt == V-1) break;
            }
        }
        return mstWt;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna