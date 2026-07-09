class Solution {
    public int removeElement(int[] nums, int val) {
       int k=0;
       for(int i=0;i<nums.length;i++){
          int start=i,end=start+1;
          //System.out.println(nums[i]+"nums");
          if(nums[i]==val){
            //System.out.println("if1");
          while(start<end && end<nums.length){
            //System.out.println("s"+start+"e"+end);
            //System.out.println(nums[start]+" "+nums[end]);
             if(nums[end]!=val){
              int temp=nums[start];
              nums[start]=nums[end];
              nums[end]=temp;
              k++;
              //System.out.println(k);
              break;
             }  
                end++;
              
            }
          }else  k++;
          
        }
        return k;
        
    }
}