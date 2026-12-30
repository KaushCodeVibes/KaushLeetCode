class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,(x,y)-> Integer.compare(x[0],y[0]));
        int n=intervals.length;
        int start1=intervals[0][0]; //1
        int end1=intervals[0][1]; //3

        //Creating Result List

        List<int[]> res= new ArrayList<>();

        for(int i=1; i<n; i++){

            int start2=intervals[i][0];
            int end2=intervals[i][1];

            //Merge Condition
            //[1,4],[5,6]: No Merge
            //[1,6],[4,9]: Merge for Better Range
            if(end1>=start2){
                start1=start1;
                end1=Math.max(end1,end2);
                continue;
            }
            res.add(new int[]{start1,end1});
            start1=start2;
            end1=end2;

        }
        //Adding Last Intervals
        res.add(new int[]{start1,end1});

        //Convert it into 2d
        
        return res.toArray(new int[res.size()][]);
    }
}