class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>map=new HashMap<>();
        int l1=s.length();
        int l2=t.length();
        if(l1!=l2) return false;
        char[] s1=s.toCharArray();
        char[] s2=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
        for(int i=0;i<l1;i++){
            if(s1[i]!=s2[i]){
                return false;
            }
        }
        return true;
    }
}
