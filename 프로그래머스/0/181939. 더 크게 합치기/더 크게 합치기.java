class Solution {
    public int solution(int a, int b) {
    
        int multiplierA = 10;
        int multiplierB = 10;
        
        while(multiplierA <= a) {
            multiplierA = multiplierA * 10;
        }
        
        while(multiplierB <= b) {
            multiplierB = multiplierB * 10;
        }
        
        int ab = a * multiplierB + b;
        int ba = b * multiplierA + a;
        
        return ab > ba ? ab : ba;
    }
}