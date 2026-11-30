import java.util.*;

class Solution {
    
    int N, M;
    int[][] arr;
    
    public int[] solution(int rows, int columns, int[][] queries) {
        N = rows; M = columns;
        arr = new int[N][M];
        
        int num = 1;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                arr[i][j] = num++;
            }
        }
        
        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            answer[i] = turn(query);
        }
        
        return answer;
    }
    
    public int turn(int[] query) {
        int sx = query[0] - 1; 
        int sy = query[1] - 1;
        int ex = query[2] - 1;
        int ey = query[3] - 1;
        
        // 윗변
        int num = Integer.MAX_VALUE;
        int upRightNum = arr[sx][ey];
        num = Math.min(num, upRightNum);
        for (int j = ey; j > sy; j--) {
            arr[sx][j] = arr[sx][j - 1];
            num = Math.min(num, arr[sx][j]);
        }
        
        // 오른변
        int downRightNum = arr[ex][ey];
        num = Math.min(num, downRightNum);
        for (int i = ex; i > sx + 1; i--) {
            arr[i][ey] = arr[i - 1][ey];
            num = Math.min(num, arr[i][ey]);
        } arr[sx + 1][ey] = upRightNum;
        
        // 아랫변
        int downLeftNum = arr[ex][sy];
        num = Math.min(num, downLeftNum);
        for (int j = sy; j < ey - 1; j++) {
            arr[ex][j] = arr[ex][j + 1];
            num = Math.min(num, arr[ex][j]);
        } arr[ex][ey - 1] = downRightNum;
        
        // 왼쪽변
        for (int i = sx; i < ex - 1; i++) {
            arr[i][sy] = arr[i + 1][sy];
            num = Math.min(num, arr[i][sy]);
        } arr[ex - 1][sy] = downLeftNum;
        
        return num;
    }
}