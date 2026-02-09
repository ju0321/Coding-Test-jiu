import java.util.*;

class Solution {
    public String[] solution(String[] players, String[] callings) {
        
         // <선수 이름, 현재 인덱스>
        Map<String, Integer> indexMap = new HashMap<>();
        
        for (int i = 0; i < players.length; i++) {
            indexMap.put(players[i], i);
        }
        
        for(String name : callings){
            int index = indexMap.get(name);  //현재 불린 선수의 인덱스 가져오기
            
            String temp = players[index - 1];
            players[index - 1] = name;
            players[index] = temp;
            
            // indexMap 갱신
            indexMap.put(name, index - 1);
            indexMap.put(temp, index);
            
        }
        
        String []answer = new String[players.length];
         
        for (Map.Entry<String, Integer> entry : indexMap.entrySet()) {
            String name = entry.getKey();
            int idx = entry.getValue();
            answer[idx] = name;
        }
            
        return answer;
    }
}