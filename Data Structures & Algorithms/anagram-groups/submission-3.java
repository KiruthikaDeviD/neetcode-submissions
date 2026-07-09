class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
       
        for(String a:strs){
            char[] array=new char[26];
            for(int i=0;i<a.length();i++){
            int index=a.charAt(i)-'a';
            array[index]++;
            }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<26;i++){
                 sb.append("#");
                 sb.append(array[i]);
            }
             String s=sb.toString();
            if(!map.containsKey(s)){
             map.put(s,new ArrayList<>());
            }
            map.get(s).add(a);

            


        }
        return new ArrayList<>(map.values());

    }
}
