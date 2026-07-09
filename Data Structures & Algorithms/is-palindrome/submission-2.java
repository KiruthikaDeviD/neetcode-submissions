class Solution {
    public boolean isPalindrome(String s) {
        
        String result = (s.replaceAll("[^a-zA-Z0-9]", "")).toLowerCase();
        int start=0,end=result.length()-1;
        //System.out.println("rea"+result);
        while(start<=end){
            
            if(result.charAt(start)!=result.charAt(end)){
               //System.out.println(result.charAt(start)+" "+result.charAt(end));
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
