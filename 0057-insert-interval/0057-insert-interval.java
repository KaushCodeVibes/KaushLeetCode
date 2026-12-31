class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        
        
        //Creating 2D Array
        int[][] MyIntervals=new int[intervals.length+1][];
        
        for(int i=0;i<intervals.length;i++){
            MyIntervals[i]=intervals[i];
        }
        MyIntervals[intervals.length]=newInterval;

        Arrays.sort(MyIntervals,(a,b)-> Integer.compare(a[0],b[0]));

        int start1=MyIntervals[0][0];
        int end1=MyIntervals[0][1];

        //Making New List for Final Answer

        List<int[]> res= new ArrayList<>();

        for(int i=1;i<MyIntervals.length;i++){

            int start2=MyIntervals[i][0];
            int end2=MyIntervals[i][1];

            if(end1>=start2){
                end1=Math.max(end1,end2);
                continue;
            }
            res.add(new int[]{start1,end1});

            start1=start2;
            end1=end2;

        }
        res.add(new int[]{start1,end1});
        
        return res.toArray(new int[res.size()][]);

    }
}