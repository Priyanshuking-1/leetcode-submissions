class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
       HashSet<Integer> set1 = new HashSet<>();
       HashSet<Integer> set2 = new HashSet<>();
       
       for(int num : nums1) set1.add(num);

       for(int num : nums2) set2.add(num);

       int cnt1 = 0;
       int cnt2 = 0;

       for(int num : nums1){
        if(set2.contains(num)) cnt1++;
       }

       for(int num : nums2){
        if(set1.contains(num)) cnt2++;
       }
       return new int[]{cnt1, cnt2};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna