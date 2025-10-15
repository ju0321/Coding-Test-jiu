import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        // 1. numbers 배열 크기만큼 String 배열 선언
        String[] nums = new String[numbers.length];
        
        //숫자를 더하는게 아니라 합치기 위해 String으로 형변환
        for (int i = 0; i < numbers.length; i++) {
            nums[i] = String.valueOf(numbers[i]);
        }

        // 2. 반환한 수 내림차순으로 정렬
        Arrays.sort(nums, new CustomCompare());

        // 3. 정렬된 문자열을 하나로 합침
        StringBuilder sb = new StringBuilder();
        for (String num : nums) {
            sb.append(num);
        }
        
         // 예외처리
        if (nums[0].equals("0")) return "0";
        
        String answer = sb.toString();
        
        return answer;
    }
}

class CustomCompare implements Comparator<String>{
    @Override
    public int compare(String a, String b){
        String ab = a + b;
        String ba = b + a;
        
        //문자열 비교해서 더 큰 수 반환
        //ba가 더 크면 양수 반환 ab가 더 크면 음수 반환
        //따라서 양수면 b -> a 순서로 
        // 음수면 a -> b 순서로
        return ba.compareTo(ab);
    }
}