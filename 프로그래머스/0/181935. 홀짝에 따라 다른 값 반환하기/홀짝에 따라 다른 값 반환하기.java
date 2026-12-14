class Solution {
    public int solution(int n) {
        
        int sum = 0;
        
        if(n % 2 == 1) {
            
            for(int i = n; i >= 1;) {
                sum = sum + i;
                i = i - 2;
            }
        } else {
            
            for(int i = n; i >= 1; ) {
                sum = sum + i * i;
                i = i - 2;
            }
        }
        
        return sum;
    }
}