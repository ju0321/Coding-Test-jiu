class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String answer = "";
        
        //mm:ss를 mmss로 바꿔주는 함수
        int pos_ms = mmss(pos);
        int op_start_ms = mmss(op_start);
        int op_end_ms = mmss(op_end);
        int video_ms = mmss(video_len);
            
        for(String c : commands){
            //오프닝 건너뛰기
            if(op_start_ms <= pos_ms && pos_ms <= op_end_ms)
                pos_ms = op_end_ms;
            
            if( c.equals("prev") ){
                pos_ms -= 10;
                if(pos_ms < 10) pos_ms = 0;
            }else if( c.equals("next")){
                pos_ms += 10;
                if(pos_ms >= video_ms) pos_ms = video_ms;
            }
            if(op_start_ms <= pos_ms && pos_ms <= op_end_ms)
            pos_ms = op_end_ms;    

        }
        int mm = pos_ms / 60;
        int ss = pos_ms % 60;

        answer = String.format("%02d:%02d", mm, ss);
    
        return answer;
    }
    
    public int mmss(String str){
        String parts[] = str.split(":");  
        int mm = Integer.parseInt(parts[0]);
        int ss = Integer.parseInt(parts[1]);
        
        return mm * 60 + ss; 
    }
}