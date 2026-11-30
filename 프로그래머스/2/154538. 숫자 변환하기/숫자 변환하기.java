import java.util.*;

class Solution {
    public int solution(int x, int y, int n) {
        int[] dp = new int[y + 1];
        Arrays.fill(dp, -1); 
        dp[x] = 0;

        for (int i = x + 1; i <= y; i++) {
            int best = Integer.MAX_VALUE;

            if (i - n >= x && dp[i - n] != -1) best = Math.min(best, dp[i - n]);
            if (i % 2 == 0 && dp[i / 2] != -1) best = Math.min(best, dp[i / 2]);
            if (i % 3 == 0 && dp[i / 3] != -1) best = Math.min(best, dp[i / 3]);

            if (best != Integer.MAX_VALUE) dp[i] = best + 1;
        }
        return dp[y];
    }
}
