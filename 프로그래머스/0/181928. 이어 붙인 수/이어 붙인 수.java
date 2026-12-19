class Solution {
    public int solution(int[] num_list) {
        
        int digit_odd = 1;
        int digit_even = 1;
        int odd = 0;
        int even = 0;
        
        for(int i=0;i<num_list.length;i++) {
            
            if(num_list[i] % 2 != 0) {
                odd = num_list[i] + odd * digit_odd;
                odd *= 10;
            } else {
                even = num_list[i] + even * digit_even;
                even *= 10;
            }
            
            System.out.println("odd = " + odd + ", digit_odd = " + digit_odd + 
                               ", even = " + even + ", digit_even = " + digit_even);
        }
        
        return odd / 10 + even / 10;
    }
}