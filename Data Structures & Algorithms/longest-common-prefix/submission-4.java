class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        Trie trie=new Trie();
        trie.insert(strs[0]);
        
        String res="";
        int n=strs[0].length();
        for(int i=0;i<strs.length;i++){
            

            if(strs[i].length()==0 || strs[i]==null) return "";
            //System.out.println("hi");
            String a=trie.prefixsearch(strs[i]);
            //System.out.println("j"+a);
            if(a.length()<=n){
                //System.out.println("res"+res);
                res=a;
                n=a.length();
           }

        }
       return res;
        
    }
}
class TrieNode{
    HashMap<Character,TrieNode>children;
    boolean last;
    public  TrieNode(){
        children=new HashMap<>();
        last=false;
    }
}
public class Trie{
   private TrieNode root;
   public Trie(){
    root=new TrieNode();
   }
   public void insert(String str){
    TrieNode current=root;
    for(char ch:str.toCharArray()){
        if(!current.children.containsKey(ch)){
            current.children.put(ch,new TrieNode());
        }
        current=current.children.get(ch);
    }
    current.last=true;
   }
   public  String prefixsearch(String str){
      TrieNode current=root;
      StringBuilder res=new StringBuilder();
      for(char a:str.toCharArray()){
        if(!current.children.containsKey(a)){
            break;
        }
        res.append(a);
        current=current.children.get(a);

      }
      return res.toString();
   }

}