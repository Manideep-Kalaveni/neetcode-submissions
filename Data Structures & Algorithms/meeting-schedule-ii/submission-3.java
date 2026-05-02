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
    public int minMeetingRooms(List<Interval> intervals) {
        int size = intervals.size();

        int[] start = new int[size];
        int[] end = new int[size];

        for(int i = 0; i < size; i++){
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int rooms = 0, endPtr = 0;

        for(int i = 0; i < size; i++){
            if(start[i] < end[endPtr]){
                rooms++;
            }
            else{
                endPtr++;
            }
        }

        return rooms;
    }
}
