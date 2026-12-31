class Solution {
    public int pivotIndex(int[] nums) {
        int ls =0,ts=0; //ls= leftsum ,ts = totalsum
        for(int i =0 ; i <nums.length; i++){
            ts = ts + nums[i];
        } 
        for(int i = 0; i < nums.length; i++){
            //ts = ls+rs+nums[i]
            //for a valid pivot rs = ls so , ts = 2*ls + nums[i]
            if ((2*ls)+nums[i]== ts) return i;
            ls = ls+nums[i];
        }
     return -1;        
    }
}