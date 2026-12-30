import java.util.*;

class Solution {
    int[][] graph;
    boolean[] visited;
    
    public int solution(int n, int[][] wires) {
        int answer = n;
        graph = new int[n+1][n+1];  //인접행렬 생성
        
        //송전탑 연결
        for(int[] wire: wires){
            int a = wire[0];
            int b = wire[1];
            
            graph[a][b] = 1;
            graph[b][a] = 1;  //무방향이기 때문에 양방향 연결
        }
        
        //전선 하나씩 끊어서 
        for(int[] wire: wires){
            int a = wire[0];
            int b = wire[1];
            
            graph[a][b] = 0;
            graph[b][a] = 0;
            
            visited = new boolean[n+1];
            
            //송전탑 개수 구하기
            int v1 = dfs(1, n);
            int v2 = n - v1;
            
            //최솟값 갱신
            answer = Math.min(answer, Math.abs(v1 - v2));
            
            //전선 복구
            graph[a][b] = 1;
            graph[b][a] = 1;
        }
        
        return answer;
    }
    
    //DFS
     private int dfs(int node, int n) {
        visited[node] = true;
        int count = 1;

        for (int i = 1; i <= n; i++) {
            if (graph[node][i] == 1 && !visited[i]) {
                count += dfs(i, n);
            }
        }

        return count;
    }
}