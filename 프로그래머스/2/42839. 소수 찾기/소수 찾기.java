import java.util.*;

class Solution {
    
    int N;
    Set<Integer> set;
    int[] arr;
    
    public int solution(String numbers) {
        N = numbers.length();
        arr = new int[N];
        set = new HashSet<>();
        
        for(int i = 0; i < N; i++) {
            int num = Integer.parseInt(numbers.charAt(i) + "");
            arr[i] = num;
        }
        
        recursion(0, new boolean[N]);
        
        int answer = 0;
        
        System.out.println(set);
        for (int value : set) {
            if (isPrimeNumber(value)) answer++;
        }
        return answer;
    }
    
    public void recursion(int num, boolean[] visited) {
        set.add(num);
        for (int i = 0; i < N; i++) {
            if (visited[i]) continue;
            visited[i] = true;
            recursion(num * 10 + arr[i], visited);
            visited[i] = false;
        }
    }
    
    public boolean isPrimeNumber(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}