class Solution {
    public int[] runningSum(int[] nums) {
        int preOld=nums[0];
        int pre1=nums[0];

        for(int i=1;i<nums.length;i++){
            
            preOld=pre1;
            pre1=preOld+nums[i];
            nums[i]=pre1; 

        }return nums;
        
    }
}