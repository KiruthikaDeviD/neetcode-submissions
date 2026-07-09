class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        int n;
        if(word1.length()<word2.length()){
        n=word1.length();
        }else{
            n=word2.length();
        }
        for(int i=0;i<n;i++){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }
        //StringBuilder a;
        if(n<word1.length()){
            //a=new StringBuilder(word1);
            sb.append(word1.substring(n));
        }else{
            //a=new StringBuilder(word2);
            sb.append(word2.substring(n));
        }
        return sb.toString();
    }
}