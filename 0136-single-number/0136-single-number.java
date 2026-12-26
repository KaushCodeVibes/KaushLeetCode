class Solution {
    public int singleNumber(int[] nums) {
        //Approch 2: XOR 

        int ans=0;

        for(int i=0; i<nums.length;i++){

            ans=nums[i]^ans;

        }return ans;
        
    }
}