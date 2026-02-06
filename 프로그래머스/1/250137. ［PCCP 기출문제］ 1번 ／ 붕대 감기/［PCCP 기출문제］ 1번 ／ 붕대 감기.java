class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        int answer = 0;
        
        int attackTime = bandage[0];  //기술 시전 시간
        int x = bandage[1]; //1초당 회복량
        int y = bandage[2]; //추가 회복량
        int maxHealth = health;
        
        int combo = 0; // 연속 성공 시간
        int idx = 0;   // 공격 인덱스

        int lastTime = attacks[attacks.length - 1][0];
        
        for (int time = 1; time <= lastTime; time++) {
            
            //몬스터의 공격시간동안 연속 성공 0되고 health 줄음
            if (idx < attacks.length && time == attacks[idx][0]) {
                health -= attacks[idx][1];
                combo = 0;   //연속 공격 초기화
                idx++;

                if (health <= 0) return -1;   //체력 0되면 죽음
            }   
            
            //체력 회복
             else{
                combo++;
                health += x;

                if (combo == attackTime) {
                    health += y;
                    combo = 0;
                }
                if(health >= maxHealth){
                    health = maxHealth; 
                } 
            }
        }
        answer = health;
        
        return answer;
    }
}