class Tuple{
    int distance; 
    int row;
    int col;
    public Tuple(int distance, int row, int col){
        this.distance = distance;
        this.row = row;
        this.col = col;
    }
}
class Solution {
    public int minCostPath(int[][] mat) {
        // code here
        int n = mat.length;
        int m = mat[0].length;
        PriorityQueue<Tuple> pq = new PriorityQueue<Tuple>((x, y) -> x.distance - y.distance);
        int[][] dist = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                dist[i][j] = (int)1e9;
            }
        }
        dist[0][0] = 0;
        pq.add(new Tuple(0,0,0));
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        
        while(pq.size() != 0){
            Tuple it = pq.poll();
            int diff = it.distance;
            int row = it.row;
            int col = it.col;
            
            if(row == n-1 && col == m-1) return diff;
            
            for(int i = 0; i< 4; i++){
                int newr = row + dr[i];
                int newc = col + dc[i];
                
                if(newr >= 0 && newr < n && newc >= 0 && newc < m){
                    int newEffort = Math.max(Math.abs(mat[row][col] - mat[newr][newc]), diff);
                    if(newEffort < dist[newr][newc]){
                        dist[newr][newc] = newEffort;
                        pq.add(new Tuple(newEffort, newr, newc));
                    }
                }
            }
        }
        return 0;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna