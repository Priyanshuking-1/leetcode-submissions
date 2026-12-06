class Pair{
    int first;
    int second;
    public Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public int minSteps(int[] arr, int start, int end) {
        // code here
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(start, 0));
        int[] dist = new int[1000];
        Arrays.fill(dist, (int)1e9);
        dist[start] = 0;
        int mod = 1000;
        int n = arr.length;
        while(!q.isEmpty()){
            int node = q.peek().first;
            int steps = q.peek().second;
            q.remove();
            if(start == end) return 0;
            for(int i = 0; i < n; i++){
                int num = (int)(arr[i] * node) % mod;
                if(steps + 1 < dist[num]){
                    dist[num] = steps + 1;
                    if(num == end) return steps + 1;
                    q.add(new Pair(num, steps + 1));
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna