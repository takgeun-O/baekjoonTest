import java.io.*;
import java.util.*;
class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        
        List<Integer> list = new ArrayList<>();
        
        // 우선 모두 -1로 초기화
        for(int i=0;i<queries.length;i++) {
            list.add(-1);
        }
        
        for(int i=0;i<queries.length;i++) {
            List<Integer> temp = new ArrayList<>();
            int s = queries[i][0];
            int e = queries[i][1];
            int k = queries[i][2];
            
            // k보다 큰 원소 모음을 따로 저장
            for(int j=s;j<=e;j++) {
                if(arr[j] > k) {
                    temp.add(arr[j]);
                }
            }
            
            // System.out.println(temp);
            
            // temp 모음 중 최소값 도출
            if(temp.size() > 0) {
                int min = temp.get(0);
                for(int j=0;j<temp.size();j++) {
                    if(temp.get(j) < min) {
                        min = temp.get(j);
                    }
                }
                list.set(i, min);    
            } else {
                list.set(i, -1);
            }
        }
        
        
        return list.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}