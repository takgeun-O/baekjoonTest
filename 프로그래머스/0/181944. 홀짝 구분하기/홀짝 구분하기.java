import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws IOException {
        
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        if(n % 2 ==0) {
            sb.append(n).append(" is even");
        } else {
            sb.append(n).append(" is odd");
        }
        
        System.out.println(sb);
    }
}