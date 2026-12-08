class Solution {
    public int smallest(int[] nums){
        int n =  nums.length;
        int ans = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(nums[i] < ans){
                ans = nums[i];
            }
        }
        return ans;
    }
    public int largest(int[] nums){
        int n =  nums.length;
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            if(nums[i] > ans){
                ans = nums[i];
            }
        }
        return ans;
    }
    public List<Integer> findMissingElements(int[] nums) {
        int small = smallest(nums);
        int large = largest(nums);
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = small; i <= large; i++){
            int num = i;
            if(!set.contains(num)){
                ans.add(num);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna