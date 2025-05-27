import java.util.*;

public class Solution {
    public int[] solution(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        stack.push(arr[0]);

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != stack.peek()) {
                stack.push(arr[i]);
            }
        }

        // Stack → Array 변환
        int[] answer = new int[stack.size()];
        for (int i = stack.size() - 1; i >= 0; i--) {
            answer[i] = stack.pop();
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] result = sol.solution(new int[]{1, 1, 3, 3, 0, 1});

        // 결과 출력
        System.out.println(Arrays.toString(result));  // [1, 3, 0, 1]
    }
}
