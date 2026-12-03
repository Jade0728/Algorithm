import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;

        // 1. 일반 큐와 최대 우선순위 큐 생성
        Queue<int[]> queue = new ArrayDeque<>();
        PriorityQueue<Integer> maxNums =
            new PriorityQueue<>(Collections.reverseOrder());

        // 2. 두 큐에 데이터 저장
        for(int i = 0; i < priorities.length; i++){
            queue.offer(new int[]{i, priorities[i]});
            maxNums.offer(priorities[i]);
        }

        // 3. 일반 큐가 빌 때까지 반복
        while(!queue.isEmpty()){
            int[] process = queue.poll();

            int index = process[0];
            int priority = process[1];

            // 4. 현재 프로세스의 우선순위가 가장 높은 경우
            if(priority == maxNums.peek()){
                answer++;
                maxNums.poll();

                // 찾고자 하는 프로세스라면 반환
                if(index == location){
                    return answer;
                }
            }
            // 5. 더 높은 우선순위가 존재하는 경우
            else{
                queue.offer(process);
            }
        }

        return answer;
    }
}