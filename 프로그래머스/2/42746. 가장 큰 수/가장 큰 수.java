import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
            return Integer.parseInt(b + a) - Integer.parseInt(a + b);
        }); 
        
        for (int i = 0; i < numbers.length; i++) {
            pq.offer(numbers[i] + "");
        }
        
        if (pq.peek().equals("0")) {
            return "0";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numbers.length; i++) {
            sb.append(pq.poll());
        }

        return sb.toString();
    }
}