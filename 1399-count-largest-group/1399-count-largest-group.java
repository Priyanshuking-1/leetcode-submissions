class Solution {
    public int countLargestGroup(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int cnt = 0;
        for(int i = 1; i <= n; i++){
            int num = i;
            int sum = 0;
            while(num > 0){
                int digit = num % 10;
                sum += digit;
                num /= 10;
                
            }
           map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        int max = Collections.max(map.values());
        
        for(int value : map.values()){
            if(value == max){
                cnt++;
            }
        }
        return cnt;
    }
}