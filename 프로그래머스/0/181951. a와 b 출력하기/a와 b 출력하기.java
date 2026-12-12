import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        
        int i = 0;
        while(st.hasMoreTokens()) {
            sb.append((char)('a' + i)).append(" = ").append(st.nextToken()).append('\n');
            i++;
        }
        
        System.out.println(sb);
    }
}