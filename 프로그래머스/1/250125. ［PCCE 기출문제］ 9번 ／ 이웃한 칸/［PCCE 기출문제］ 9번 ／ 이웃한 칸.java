class Solution {
    public int solution(String[][] board, int h, int w) {
        int answer = 0;
        
        int n = board.length;  //정수를 저장할 변수
        int count = 0;
        
        int []dh = {0, 1, -1, 0};
        int []dw = {1, 0, 0, -1};   //h와 w 변화량
        
        for(int i=0; i<4; i++){
            int h_check = h + dh[i];
            int w_check = w + dw[i];   //체크할 칸의 w 좌표
             String target = board[h][w];  
            
            if(h_check >= 0 && h_check < n && w_check >= 0 && w_check < n){
                if (target.equals(board[h_check][w_check])) 
                    count++;
            }
            
        }
        answer = count;
        
        return answer;
    }
}