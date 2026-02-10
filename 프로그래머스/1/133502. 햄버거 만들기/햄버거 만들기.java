import java.util.*;

class Solution {
    public int solution(int[] ingredient) {
        int answer = 0;
        
        Stack<Integer> stack = new Stack<>();
        
        for(int n : ingredient){
            stack.push(n);  //stack에 값 하나씩 추가
            if(stack.size() >= 4){
                int a = stack.get(stack.size() - 4);
                int b = stack.get(stack.size() - 3);
                int c = stack.get(stack.size() - 2);
                int d = stack.get(stack.size() - 1);
                
                
                if (a == 1 && b == 2 && c == 3 && d == 1) {
                    // 최근 4개가 1-2-3-1이면 제거
                    stack.pop();
                    stack.pop();
                    stack.pop();
                    stack.pop();
                    
                    answer++;  //햄버거 수 카운트
                }
            }
        }
        
        return answer;
    }
}