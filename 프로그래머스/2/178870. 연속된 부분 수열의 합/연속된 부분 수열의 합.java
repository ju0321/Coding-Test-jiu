class Solution {
    public int[] solution(int[] sequence, int k) {

        int left = 0;
        int sum = 0;

        int bestLen = Integer.MAX_VALUE;
        int[] answer = new int[]{0,0};

        //오른쪽 포인터는 0부터 차례로 순회
        for(int right = 0; right < sequence.length; right++){
            sum += sequence[right];

            // 합이 k보다 크면 왼쪽 포인터 앞으로 한 칸 옮기기
            while(sum > k){
                sum -= sequence[left++];
            }

            // 합이 k면 후보 검사
            if(sum == k){
                int len = right - left;

                if(len < bestLen){
                    bestLen = len;
                    answer[0] = left;
                    answer[1] = right;
                }
            }
        }

        return answer;
    }
}