class Solution {
    public int[] twoSum(int[] numbers, int target) {
      int[] arr=new int[2];
      int start=0,end=numbers.length-1;
      while(start<end){
        int n=numbers[start]+numbers[end];
        if(n==target){
           arr[0]=start+1;
           arr[1]=end+1;
           break;
        }else if(n>target){
            
            end--;
        }else{
          start++;
        }
      }
      return arr;  
    }
    
    
}
