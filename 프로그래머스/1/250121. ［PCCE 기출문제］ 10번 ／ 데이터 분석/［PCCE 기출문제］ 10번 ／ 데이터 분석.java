import java.util.*;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
       
        //ext와 sort_by 해당하는 문자열 찾기
        int extIdx = getIndex(ext);
        int sortIdx = getIndex(sort_by);
        
        //ext에 의해 분리되는 값들을 list에 담기 - 데이터 크기를
        //가늠할 수 없기 때문에 ArrayList 사용
        ArrayList<int[]> list = new ArrayList<>();
        
        //데이터에서 ext값이 val_ext보다 작은 데이터만 뽑은 후
        for(int[] i : data){
            if(i[extIdx] < val_ext)
                list.add(i);
            
        }
        
        list.sort(new Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
            return a[sortIdx] - b[sortIdx];
            }
        });
            
        int[][] answer = new int[list.size()][];
    
        for(int i=0; i<list.size(); i++){
            answer[i] = list.get(i);
        }
    
        return answer;
    }
    
    public int getIndex(String str){
        if(str.equals("code")) return 0;
        if(str.equals("date")) return 1;
        if(str.equals("maximum")) return 2;
        if(str.equals("remain")) return 3;
        return -1;
    }
}