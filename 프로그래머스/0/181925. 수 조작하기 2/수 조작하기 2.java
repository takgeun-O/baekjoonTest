class Solution {
    public String solution(int[] numLog) {
        
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<numLog.length-1;i++) {
            
            int next = numLog[i+1];
            int prev = numLog[i];
            
            if(next - prev == 1) sb.append('w');
            else if(next - prev == -1) sb.append('s');
            else if(next - prev == 10) sb.append('d');
            else if(next - prev == -10) sb.append('a');
        }
        
        return sb.toString();
    }
}