class tuple{
    int first, second, third;
    public tuple(int first, int second, int third){
        this.first = first;
        this.second = second;
        this.third = third;
    }    
}
class Solution {
    public int shortestPath(int[][] mat, int[] src, int[] dest) {
        // code here
        if(mat[src[0]][src[1]] == 0 || mat[dest[0]][dest[1]] == 0)
        return -1;

        if(src[0] == dest[0] && src[1] == dest[1])
        return 0;
        Queue<tuple> q = new LinkedList<>();
        int n = mat.length;
        int m = mat[0].length;
        int[][] dist = new int[n][m];
        for(int i = 0; i< n; i++){
            for(int j =0; j< m; j++){
                dist[i][j] = (int)(1e9);
            }
        }
        dist[src[0]][src[1]] = 0;
        q.add(new tuple(0, src[0], src[1]));
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        
        while(!q.isEmpty()){
            tuple it = q.poll();
            int dis = it.first;
            int r =it.second;
            int c = it.third;
            
            for(int i = 0; i< 4; i++){
                int nrow = r + dr[i];
                int ncol = c + dc[i];
                
                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && mat[nrow][ncol] == 1
                && dis + 1 < dist[nrow][ncol]){
                    dist[nrow][ncol] = 1 + dis;
                    
                    if(nrow == dest[0] && ncol == dest[1]) return dis + 1;
                    q.add(new tuple(1 + dis, nrow, ncol));
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna