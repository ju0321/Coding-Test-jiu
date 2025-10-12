import java.util.*;

class Process {   //프로세스라는 객체 만들기
    int index;  //원래 위치
    int priority;  //우선순위

    Process(int index, int priority) {
        this.index = index;
        this.priority = priority;
    }
}

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;

        Queue<Process> q = new LinkedList<>();

        for (int i = 0; i < priorities.length; i++) {
            q.add(new Process(i, priorities[i])); 
            // 큐에 프로세스 추가. 
            //실제 위치와 우선순위 정보를 가진 프로세스 객체를 큐에 저장 
        }

        int order = 0;  //실행 횟수
        
        while (!q.isEmpty()) {
            Process process = q.poll(); // 큐에서 하나 꺼냄
            boolean isHigher = false;

            // 우선순위 높은 프로세스가 있는지 확인
            for (Process p : q) {
                if (p.priority > process.priority) {
                    isHigher = true;  
                    break; //우선순위 높은 프로세스 하나라도 있으면 중단
                }
            }

            if (isHigher) {//우선순위 높은 프로세스 있으면
                q.add(process); // 꺼낸 프로세스 다시 큐 뒤로 넣기
            } else {//우선순위 높은 프로세스 없으면
                order++; // 실행 순서 증가
                if (process.index == location) {
                    answer = order;
                    break; //실행 순서 알고싶은 프로세스 순서되면 종료
                }
            }
        }
        return answer;
    }
}
