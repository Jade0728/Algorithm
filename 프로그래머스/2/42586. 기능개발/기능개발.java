import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
         
        //앞 기능이 끝나야 뒤기능 개발 가능
        //앞 기능 배포될 때 뒤 기능도 같이 배포됨
        //배포는 하루에 한번, 하루의 끝에 이루어짐
        
        // 필요한 작업 일수는 구해보자
        // (100-progresses[i])/speeds[i] -> 이후 반올림
        // [7,3,10]
        
        ArrayList<Integer> answer= new ArrayList<>();
        int n= progresses.length;
        
        int[] days=new int[n];
        for(int i=0;i<n;i++){
            int remaining=100-progresses[i];
            int day=(remaining+speeds[i]-1)/speeds[i];
            days[i]=day;
        }
        //7.3.9
        int currentDeploy=days[0];
        int count=1;
        for(int i=1; i<n; i++){
            if(days[i]<=currentDeploy){
                count++;
            }
            else{
                currentDeploy=days[i];
                answer.add(count);
                count=1;
            }
        }
        answer.add(count);
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
        
    }
}