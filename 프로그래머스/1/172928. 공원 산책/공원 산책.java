import java.io.*;
import java.util.*;
class Solution {
    public int[] solution(String[] park, String[] routes) {
        
        char[][] arr = new char[park.length][park[0].length()];
        int startRow = 0;
        int startCol = 0;
        
        // 이차원 배열로 지도 저장할 때 시작점 위치도 같이 저장하기
        for(int i=0;i<arr.length;i++) {
            for(int j=0;j<arr[i].length;j++) {
                arr[i][j] = park[i].charAt(j);
                if('S' == park[i].charAt(j)) {
                    startRow = i;
                    startCol = j;
                }
            }
        }
        
        // 시작점 체크 완료
        // System.out.println(startRow + ", " + startCol);
        
        // for(int i=0;i<arr.length;i++) {
        //     for(int j=0;j<arr[i].length;j++) {
        //         System.out.print(arr[i][j]);
        //     }
        //     System.out.println();
        // }
        
        // 초기 result는 시작점으로 설정
        int[] result = new int[2];
        int positionX = startCol;
        int positionY = startRow;
        
        for(String route : routes) {
            StringTokenizer st = new StringTokenizer(route);
            String direction = st.nextToken();
            int count = Integer.parseInt(st.nextToken());
            int flag = 0;
            // System.out.println(direction + ", " + count);
            
            if("N".equals(direction)) {
                if((positionY - count) >= 0) {
                    // 가는 중간에 'X' 만나면 바로 중단
                    for(int i=positionY;i>positionY-count;i--) {
                        if(arr[i][positionX] == 'X') {
                            flag = 1;
                            break;
                        }
                    }
                    if(flag == 0 && arr[positionY - count][positionX] != 'X') {
                        positionY -= count;   
                    }
                }
            } else if("S".equals(direction)) {
                if((positionY + count) < arr.length) {
                    // 가는 중간에 'X' 만나면 바로 중단
                    for(int i=positionY;i<positionY+count;i++) {
                        if(arr[i][positionX] == 'X') {
                            flag = 1;
                            break;
                        }
                    }
                    if(flag == 0 && arr[positionY + count][positionX] != 'X') {
                        positionY += count;
                    }
                }
            } else if("W".equals(direction)) {
                if((positionX - count) >= 0) {
                    // 가는 중간에 'X' 만나면 바로 중단
                    for(int i=positionX;i>positionX-count;i--) {
                        if(arr[positionY][i] == 'X') {
                            flag = 1;
                            break;
                        }
                    }
                    if(flag == 0 && arr[positionY][positionX - count] != 'X') {
                        positionX -= count;
                    }
                }
            } else if("E".equals(direction)) {
                if((positionX + count) < arr[0].length) {
                    // 가는 중간에 'X' 만나면 바로 중단
                    for(int i=positionX;i<positionX+count;i++) {
                        if(arr[positionY][i] == 'X') {
                            flag = 1;
                            break;
                        }
                    }
                    if(flag == 0 && arr[positionY][positionX + count] != 'X') {
                        positionX += count;
                    }
                }
            }
            
            // 현재 위치 체크
            // arr[positionY][positionX] = 'V';
            // for(int i=0;i<arr.length;i++) {
            //     for(int j=0;j<arr[0].length;j++) {
            //         System.out.print(arr[i][j]);
            //     }
            //     System.out.println();
            // }
            // System.out.println();
        }
        
        result[0] = positionY;
        result[1] = positionX;
        
        return result;
    }
}