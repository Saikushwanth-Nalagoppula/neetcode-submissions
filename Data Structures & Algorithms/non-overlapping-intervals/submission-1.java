class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[1]-b[1]);
        int n=intervals.length;
        int cnt=0;
        int free_time=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(intervals[i][0]>=free_time){
                free_time=intervals[i][1];
            }
            else{
                cnt++;
            }
        }
        return cnt;
    }
}
