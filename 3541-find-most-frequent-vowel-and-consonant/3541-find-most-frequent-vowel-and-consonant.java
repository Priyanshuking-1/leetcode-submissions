class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        int max1 = 0;
        int max2 = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                map1.put(ch, map1.getOrDefault(ch, 0) + 1);
            }
            else{
                map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            }
            for(char it : map1.keySet()){
                if(map1.get(it) > max1){
                    max1 = map1.get(it);
                }
            }
            for(char it : map2.keySet()){
                if(map2.get(it) > max2){
                    max2 = map2.get(it);
                }
            }
        }
        return max1 + max2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna