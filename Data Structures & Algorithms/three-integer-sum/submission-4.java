class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      List<List<Integer>>res=new ArrayList<>();
      Arrays.sort(nums);
      int start=0,n=nums.length;
      //System.out.println("n"+n);
      for(int i=n-1;i>=0;i--){
        start=0;
        int end=i-1;
        if(i < n-1 && nums[i] == nums[i+1]) continue;
        //System.out.println("st"+start+"end"+end);
        while(start<end){
          int ans=nums[i]+nums[start]+nums[end];
          //System.out.println("ans"+ans);
          if(ans<0){
            start++;
          }else if(ans>0){
            end--;
          }else{
             List<Integer>row=new ArrayList<>();
            row.add(nums[start]);
            row.add(nums[end]);
            row.add(nums[i]);
            res.add(row);
            //System.out.println("row");
            //for(int y:row){
            //System.out.println(y);
            //}
            start++;
            end--;
            while(start < end && nums[start] == nums[start-1]) start++;
            while(start < end && nums[end] == nums[end+1]) end--;




          }
           
        }

      }
      
      return res;
        
    }
}
