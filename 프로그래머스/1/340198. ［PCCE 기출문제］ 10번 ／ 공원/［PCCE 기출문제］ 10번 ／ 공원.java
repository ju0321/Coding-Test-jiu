import java.util.*;

class Solution {
    public int solution(int[] mats, String[][] park) {
        int row = park.length;
        int col = park[0].length;

        Arrays.sort(mats);   //mats 정렬 (큰 것부터 검사)

        for (int i = mats.length - 1; i >= 0; i--) {
            int size = mats[i];

            for (int r = 0; r <= row - size; r++) {  //매트의 끝 지점이 넘어가지 않도록
                for (int c = 0; c <= col - size; c++) {

                    boolean canPlace = true;

                    for (int x = r; x < r + size; x++) {
                        for (int y = c; y < c + size; y++) {
                            if (!park[x][y].equals("-1")) {  //순회 도중 -1 아니면
                                canPlace = false;
                                break;
                            }
                        }
                        if (!canPlace) break;
                    }

                    if (canPlace) return size;
                }
            }
        }

        return -1;  // 모든 매트 시도 실패 시
    }
}
