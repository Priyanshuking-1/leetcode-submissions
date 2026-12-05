class Solution {
    public int numDifferentIntegers(String word) {
        int n = word.length();
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            if(Character.isDigit(word.charAt(i))){
                StringBuilder sb = new StringBuilder();

                while(i < n && Character.isDigit(word.charAt(i))){
                    sb.append(word.charAt(i));
                    i++;
                }
                String num = sb.toString().replaceFirst("^0+(?!$)", "");
                set.add(num);
            }
        }
        return set.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna