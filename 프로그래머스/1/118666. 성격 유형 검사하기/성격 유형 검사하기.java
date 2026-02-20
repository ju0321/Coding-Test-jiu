import java.util.*;

class Solution {
    public String solution(String[] survey, int[] choices) {
        
        //<성격 문자, 점수> 
        Map <Character, Integer> score = new HashMap<>(); 
        
         //성격 8개 점수 0으로 초기화해서 score map에 넣기
        char[] types = {'R','T','C','F','J','M','A','N'};  
        for(char t : types) score.put(t, 0);
        
        for(int i=0; i<survey.length; i++){
            
            char disagree = survey[i].charAt(0);  //비동의 관련 선택시 받는 성격유형-앞글자 
            char agree = survey[i].charAt(1);     //동의 - 뒷글자
            
            int choice = choices[i];  //현재 선택값
            
            switch(choice){
                case 1:
                    //map에 <disagree 문자, 점수> 넣기 
                    score.put(disagree, score.get(disagree) + 3);
                    break;
                case 2:
                    score.put(disagree, score.get(disagree) + 2);
                    break;
                case 3:
                    score.put(disagree, score.get(disagree) + 1);
                    break;
                case 5:
                    score.put(agree, score.get(agree) + 1);  
                    break;
                case 6:
                    score.put(agree, score.get(agree) + 2);  
                    break;
                case 7:
                    score.put(agree, score.get(agree) + 3);  
                    break;
            }
        }
        String answer = "";

        // 각 성격쌍 비교해서 더 높은 쪽 선택
        answer += score.get('R') >= score.get('T') ? "R":"T";
        answer += score.get('C') >= score.get('F') ? "C":"F";
        answer += score.get('J') >= score.get('M') ? "J":"M";
        answer += score.get('A') >= score.get('N') ? "A":"N";
        
        return answer;
    }
}
