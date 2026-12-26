class Solution {
    public int singleNumber(int[] nums) {
        //Approch 1: HashMap

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        //Find the Unique Number
        for(int i=0;i<nums.length;i++){
            if(map.get(nums[i])==1 ){
                return  nums[i];
            }
        }
        return -1;
 
    }
}