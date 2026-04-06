import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        //서로 다른 귤의 종류가 최소일때..
        //귤 k개를 고를때 크기가 서로 다른 종류의 수 최솟값=?
        
        //종류, 갯수
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<tangerine.length; i++){
            if(map.containsKey(tangerine[i])){
            map.put(tangerine[i], map.get(tangerine[i]) + 1);
            }else{
                map.put(tangerine[i], 1);
            }
        }
        
        // 2. 개수 리스트로 변환
        List<Integer> list = new ArrayList<>(map.values());
        
        // 3. 내림차순 정렬
        list.sort(Collections.reverseOrder());
        
        // 4. k개 채우기
        int sum = 0;
        int answer = 0;
        
        for (int count : list) {
            sum += count;
            answer++;
            if (sum >= k) break;
        }
        return answer;
    }
}