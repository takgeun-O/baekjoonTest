class Solution {
    public String solution(String my_string, String overwrite_string, int s) {
        String str = my_string;
        
        StringBuilder sb = new StringBuilder();
        
        int overwrite_string_index = 0;
        for(int i=0;i<my_string.length();i++) {
            
            if(i < s) {
                sb.append(str.charAt(i));
            } else if(i >= s && i < overwrite_string.length() + s) {
                sb.append(overwrite_string.charAt(overwrite_string_index++));
            } else {
                sb.append(str.charAt(i));
            }
        }
        
        // System.out.println(sb);
        
        return sb.toString();
    }
}