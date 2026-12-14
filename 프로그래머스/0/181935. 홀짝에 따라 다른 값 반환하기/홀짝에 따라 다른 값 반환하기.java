class Solution {
    public int solution(int n) {
        
        // 홀수 k^2
        // 짝수 2k(k+1)(2k+1)/3
        if(n % 2 == 1) {
            int k = (n + 1) / 2;
            return k * k;
        } else {
            int k = n / 2;
            return 2 * k * (k+1) * (2 * k + 1) / 3;
        }
    }
}