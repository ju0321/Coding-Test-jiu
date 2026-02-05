class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        int answer = 0;
        
        //출근 가능 시간 = schedules[i] + 10해서 갱신하기
        for(int i=0; i<schedules.length; i++) {
            int h = schedules[i] / 100;
            int m = schedules[i] % 100;

            m += 10;
            if (m >= 60) {
                h += 1;
                m -= 60;
            }
            schedules[i] = h * 100 + m;
        }
        
        //schedules[j]와 timelogs[i][j] 비교
         for (int i = 0; i < timelogs.length; i++) {
            boolean ok = true;

            for (int j = 0; j < 7; j++) {
                // 주말 제외
                int day = (startday - 1 + j) % 7;
                if (day >= 5) continue; // 5=토, 6=일

                if (timelogs[i][j] > schedules[i]) {
                    ok = false;
                    break;
                }
            }

            if (ok) answer++;
            
        }
        return answer;
    }
}