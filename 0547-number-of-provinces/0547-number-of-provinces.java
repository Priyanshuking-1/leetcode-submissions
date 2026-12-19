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
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        
        MyDSU ds = new MyDSU(n);

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(isConnected[i][j] == 1){
                    ds.unionSet(i, j);
                }
            }
        } 
        int cnt = 0;
        for(int i = 0; i < n; i++){
            if(ds.find(i) == i) cnt++;
        }
        return cnt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna