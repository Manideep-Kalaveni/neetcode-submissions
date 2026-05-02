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
        // (a,b) -> (a[0]-b[0])
        Collections.sort(intervals,(x,y) -> (x.start - y.start));
        int n = intervals.size();
        for(int i = 0 ; i < n-1 ; i++){
            if(intervals.get(i).end > intervals.get(i+1).start){
                return false;
            }
        }
        return true;
    }
}
