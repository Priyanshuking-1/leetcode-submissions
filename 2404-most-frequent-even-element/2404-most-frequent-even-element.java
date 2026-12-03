class Solution {
    public boolean isEven(int num){
        if(num % 2 == 0) return true;
        else return false;
    }
    public int mostFrequentEven(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int ans = -1;
        int max = 0;

        for(int i = 0; i < n; i++){
            if(isEven(nums[i])){
                int frequency = map.get(nums[i]);
                if(frequency > max){
                    max = frequency;
                    ans = nums[i];
                }
                else if(frequency == max){
                    ans = Math.min(ans, nums[i]);
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna