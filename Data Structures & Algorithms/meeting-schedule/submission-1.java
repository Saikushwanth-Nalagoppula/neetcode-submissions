/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int n=intervals.size();
        Collections.sort(intervals,(a,b)->a.end-b.end);
        int free_time=-1;
        for(int i=0;i<n;i++){
            if(intervals.get(i).start>=free_time){
                free_time=intervals.get(i).end;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
