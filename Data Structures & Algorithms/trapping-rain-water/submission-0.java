class Solution {
    public int trap(int[] height) {
        int w=0,left=0,right=height.length-1;
     int lm=0,rm=0;
     while(left<right){
         if(height[left]<=height[right]){
             if(height[left]>lm){
                 lm=height[left];
             }else{
                 w+=lm-height[left];
             }
             left++;
         }else{
             if(height[right]>rm){
                 rm=height[right];
             }else{
                 w+=rm-height[right];
             }
             right--;
         }
     }
     return w;
    }
}
