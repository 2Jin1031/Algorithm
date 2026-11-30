import java.util.*;

class Solution {
    
    int[] dx = {0, 1, 0, -1};
    int[] dy = {1, 0, -1, 0};
    
    int N, M;
    String[] maps;
    
    public int solution(String[] maps) {
        N = maps.length; M = maps[0].length();
        this.maps = maps;
        
        int sx = 0, sy = 0, lx = 0, ly = 0, ex = 0, ey = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (maps[i].charAt(j) == 'S') {
                    sx = i; sy = j; 
                }
                
                if (maps[i].charAt(j) == 'L') {
                    lx = i; ly = j; 
                }
                
                if (maps[i].charAt(j) == 'E') {
                    ex = i; ey = j; 
                }
            }
        }
        
        int answer1 = BFS(sx, sy, lx, ly);
        int answer2 = BFS(lx, ly, ex, ey);
        
        if (answer1 == -1 || answer2 == -1) {
            return -1;
        }
        return answer1 + answer2;
    }
    
    public int BFS(int sx, int sy, int ex, int ey) {
        boolean[][] visited = new boolean[N][M];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sx, sy, 0});
        visited[sx][sy] = true;
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int currentX = current[0];
            int currentY = current[1];
            int count = current[2];
            
            if (currentX == ex && currentY == ey) {
                return count;
            }
            
            for (int i = 0; i < 4; i++) {
                int nextX = currentX + dx[i];
                int nextY = currentY + dy[i];
                
                if (!isValidCoordinate(nextX, nextY) || maps[nextX].charAt(nextY) == 'X') {
                    continue;
                }
                
                if (visited[nextX][nextY]) {
                    continue;
                }
                
                queue.offer(new int[]{nextX, nextY, count + 1});
                visited[nextX][nextY] = true;
            }
        }
        return -1;
    }
    
    public boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}