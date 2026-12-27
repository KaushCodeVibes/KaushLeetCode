class Solution {
    public int maximumSum(int[] arr) {
        //We Can delete one value from Array to Get Max Result;

   
        int noDelete=arr[0];
        int oneDelete=Integer.MIN_VALUE;
        int res=arr[0];

        for(int i=1; i<arr.length; i++){

            int prevNoDelete=noDelete;

            noDelete=Math.max(arr[i], noDelete+arr[i]);

            if(oneDelete==Integer.MIN_VALUE){
                oneDelete=prevNoDelete;
            }else{
                oneDelete=Math.max(prevNoDelete, oneDelete+arr[i]);
            }

            res= Math.max(res,Math.max(noDelete,oneDelete));
        
        }return res;
        
    }
}