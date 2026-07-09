class Solution {
    public int singleNumber(int[] nums) {
       int res=0;
       for(int h:nums){
        res^=h;
       }
       return res;
      }  
      
}
