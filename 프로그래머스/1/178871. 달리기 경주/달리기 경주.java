import java.io.*;
import java.util.*;
class Solution {
    public String[] solution(String[] players, String[] callings) {
        
        // 각 선수별 위치 저장
        Map<String, Integer> map = new HashMap<>();
        
        for(int i=0;i<players.length;i++) {
            map.put(players[i], i);
        }
        
        for(int i=0;i<callings.length;i++) {
            
            // 추월한 선수의 현재 위치
            int position = map.get(callings[i]);
            
            // 추월당한 선수의 이름
            String name = players[position-1];
            
            // 순위 교환
            players[position-1] = players[position];
            players[position] = name;
            
            // map 갱신
            map.put(callings[i], position-1);
            map.put(name, position);
        }
        
        return players;
        
    }
}