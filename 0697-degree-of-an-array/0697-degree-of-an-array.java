class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer, Integer> first = new HashMap<>();
        HashMap<Integer, Integer> freq = new HashMap<>();
        int degree = 0;
        int ans = nums.length;
        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            first.putIfAbsent(num, i);
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            if(freq.get(num) > degree){
                degree = freq.get(num);
                ans = i - first.get(num) + 1;
            }
            else if(freq.get(num) == degree){
                ans = Math.min(ans, i - first.get(num) + 1);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna