class Solution {
    public int[] solution(int n, int s) {
        // n: 원소 개수, s: 원수들의 합
        int[] answer = new int [n];    //최고의 집합
        
        if(s<n) return new int[]{-1};
        
        int q = s / n;
        int r = s % n;
            
        //곱이 최대가 되려면 원소의 크기가 최대한 균등해야함
        //n이  1일때 -1 return (예외처리)
        //s % n = q ... r --> q는 원소, r개수 만큼 q+1
        
         // n-r개는 q로 채우고, r개는 q+1로 채우기
        for (int i = 0; i < n; i++) {
            if (i < n - r) {
                answer[i] = q;
            } else {
                answer[i] = q + 1;
            }
        }
        
        
        return answer;
    }
}