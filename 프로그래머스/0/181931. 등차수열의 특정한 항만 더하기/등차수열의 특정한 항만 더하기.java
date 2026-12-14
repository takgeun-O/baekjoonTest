class Solution {
    public int solution(int a, int d, boolean[] included) {
        
        int result = 0;
        int target = a;
        for(int i=0;i<included.length;i++) {
            
            if(included[i] == true) {
                result = result + target;
            }
            
            target = target + d;
        }
        
        return result;
    }
}