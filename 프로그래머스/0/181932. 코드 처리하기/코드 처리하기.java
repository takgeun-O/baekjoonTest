class Solution {
    public String solution(String code) {
        
        int mode = 0;
        StringBuilder sb = new StringBuilder();
        
        for(int idx=0; idx<code.length();idx++) {
            
            char target = code.charAt(idx);
            if(mode == 0) {
                if((target != '1') && (idx % 2 == 0)) {
                    sb.append(target);
                } else if (target == '1') {
                    mode = 1;
                }
            } else if (mode == 1) {
                if((target != '1') && (idx % 2 == 1)) {
                    sb.append(target);
                } else if (target == '1') {
                    mode = 0;
                }
            }
            
            // System.out.println("target = " + target + ", idx = " + idx + ", mode = " + mode + ", ret = " + sb);
        }
        
        String ret = sb.toString();
        
        if(ret.length() == 0) {
            return "EMPTY";
        }
        
        return ret;
    }
}