class Solution {
    public boolean validPalindrome(String s) {
     
      int start=0,end=s.length()-1,c=2;
      while(start<end){
        //System.out.println("st"+start+"end"+end);
        if(s.charAt(start)!=s.charAt(end)){
          //c--;
          //if(c<=0){ return false;}

          return palindrome(s,start,end-1)||palindrome(s,start+1,end);
           
         
         
        }
        start++;
        end--;
        
      }
      
      return true;
      
        
    }
    public boolean palindrome(String s,int start,int end){
      //int start=0,end=s.length()-1;
      //if(s.length()==1) return false;
      while(start<end){
        if(s.charAt(start)!=s.charAt(end)){
           return false;
         
        }
        start++;
        end--;
      }
      
      return true;
    }
}