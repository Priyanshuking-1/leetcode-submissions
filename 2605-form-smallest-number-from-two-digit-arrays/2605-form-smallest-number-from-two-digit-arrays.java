class Solution {
    int smallest(int[] arr){
        int n = arr.length;
        int smallest = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        return smallest;
    }
    public int minNumber(int[] nums1, int[] nums2) {
        int common = Integer.MAX_VALUE;
        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums2.length; j++){
                if(nums1[i] == nums2[j]){
                    common = Math.min(common, nums1[i]);
                }
            }
        }
        if(common != Integer.MAX_VALUE) return common;
        int small1 = smallest(nums1);
        int small2 = smallest(nums2);
        if(small1 < small2){
            return small1 * 10 + small2;
        }
        else return small2 * 10 + small1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna