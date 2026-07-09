class MyHashMap {
   class Node{
    int key;
    int value;
    Node next;
    Node(int key,int value){
        this.key=key;
        this.value=value;
    }
   }
   private int size=1000;
   private Node[] bucket;
    public MyHashMap() {
        bucket=new Node[size];
    }
    public int hash(int key){
        int index=key%size;
        return index;
    }
    
    public void put(int key, int value) {
        int index=hash(key);
        Node head=bucket[index];
        while(head!=null){
            if(head.key==key){
                head.value=value;
                return;
            }
            head=head.next;
        }
        Node temp=new Node(key,value);
        temp.next=bucket[index];
        bucket[index]=temp;
        
    }
    
    public int get(int key) {
        int index=hash(key);
        Node head=bucket[index];
        while(head!=null){
            if(head.key==key){
                return head.value;
            }
            head=head.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        int index=hash(key);
        Node head=bucket[index];
        Node prev=null;
        while(head!=null){
            if(head.key==key){
                if(prev==null){
                    bucket[index]=head.next;
                }else{
                    prev.next=head.next;
                }
                return;
            }
            prev=head;
            head=head.next;
        }
        
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */