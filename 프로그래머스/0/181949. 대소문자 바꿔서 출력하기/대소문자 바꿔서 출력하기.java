import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringBuilder sb = new StringBuilder();
        
        // 대문자 변환 = 소문자 - 32
        // 소문자 변환 = 대문자 + 32
        String str = br.readLine();
        
        for(int i = 0; i<str.length() ;i++) {
            // 대문자일 때
            if(str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') {
                sb.append((char)(str.charAt(i) + 32));
            } else if(str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                sb.append((char)(str.charAt(i) - 32));
            }
        }
        
        System.out.println(sb);
    }
}