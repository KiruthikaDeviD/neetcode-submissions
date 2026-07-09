class WordDictionary {
    class TrieNode{
        HashMap<Character,TrieNode>children;
        boolean isEndword;
        public TrieNode(){
            children=new HashMap();
            isEndword=false;
        }
    }
    private TrieNode root;
    public WordDictionary() {
        root=new TrieNode();
    }
    public void addWord(String word) {
        TrieNode current=root;
        for(char ch:word.toCharArray()){
            if(!current.children.containsKey(ch)){
                current.children.put(ch,new TrieNode());
            }
            current=current.children.get(ch);
        }
        current.isEndword=true;

    }

    public boolean search(String word) {
        return searchhelper(word,0,root);
           
    }
    public boolean searchhelper(String word,int index,TrieNode current){
        if(index==word.length()){
            return current.isEndword;
        }
        char ch=word.charAt(index);
        if(ch=='.'){
            for(TrieNode child:current.children.values()){
                if(searchhelper(word,index+1,child)){
                    return true;
                }
            }
            return false;
        }
        if(!current.children.containsKey(ch)){
            return false;
        }
        return searchhelper(word,index+1,current.children.get(ch));
    }

}
