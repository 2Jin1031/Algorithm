import java.util.*;

class Solution {
    
    int N, M;
    int[][] dp;
    
    public int solution(int[][] board) {
        N = board.length; M = board[0].length;
        dp = new int[N][M];
        
        
        int answer = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (i == 0 || j == 0 || board[i][j] == 0) {
                    dp[i][j] = board[i][j];
                }
                else {
                    int tmp = Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                    dp[i][j] = (tmp == 0 ? 1 : tmp + 1);
                }
                
                answer = Math.max(answer, dp[i][j]);
            }
        }
        return answer * answer;
    }
    
    
}