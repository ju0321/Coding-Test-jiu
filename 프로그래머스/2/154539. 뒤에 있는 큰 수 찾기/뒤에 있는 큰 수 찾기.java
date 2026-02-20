import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        int[] result = new int[numbers.length];
        Stack<Integer> stack = new Stack<>(); // 인덱스 저장

        for (int i = 0; i < numbers.length; i++) {

            //스택이 비어있지 않고 && 아직 큰 수를 못찾은 숫자(스택 맨 위) < 지금 숫자  
            //
            while (!stack.isEmpty() && numbers[stack.peek()] < numbers[i]) {
                result[stack.pop()] = numbers[i]; //peek했던 자리 인덱스 꺼내서 큰 수 넣기
            }

            stack.push(i);  //스택 비어있으면 push. 아직 큰 수 못찾은 인덱스 넣기
        }

        while (!stack.isEmpty()) {
            result[stack.pop()] = -1;
        }

        return result;
    }
}
