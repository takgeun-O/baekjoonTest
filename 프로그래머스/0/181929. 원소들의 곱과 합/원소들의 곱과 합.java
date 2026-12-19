class Solution {
    public int solution(int[] num_list) {
        
        int complexity = 1;
        int sum = 0;
        for(int i=0;i<num_list.length;i++) {
            complexity = complexity * num_list[i];
            sum = sum + num_list[i];
        }
        
        return complexity < sum * sum
            ? 1
            : 0;
    }
}