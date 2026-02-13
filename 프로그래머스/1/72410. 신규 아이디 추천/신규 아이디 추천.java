import java.util.*;

class Solution {
    public String solution(String new_id) {
        
        new_id = new_id.toLowerCase();  //1단계
        
        new_id = new_id.replaceAll("[^a-z0-9-_.]", ""); //2단계
        new_id = new_id.replaceAll("\\.+", ".");   //3단계
        new_id = new_id.replaceAll("^\\.|\\.$", "");  //4단계

        if(new_id.isEmpty()) new_id = "a";   //5단계
        
        if(new_id.length() >= 16){
            new_id = new_id.substring(0, 15);   //6단계
             new_id = new_id.replaceAll("\\.$", "");  //4단계-끝점제거
        }
        
        if(new_id.length() <= 2){
            String last = new_id.substring(new_id.length() - 1);
            while(new_id.length() < 3) new_id += last;
        }       
        
        return new_id;
    }
}