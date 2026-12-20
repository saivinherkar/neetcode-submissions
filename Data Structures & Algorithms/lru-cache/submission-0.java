class LRUCache {
    
    class Node {
        int key;
        int val;
        Node next;
        Node prev;
        public Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    HashMap<Integer, Node> map;
    int cap;
    Node head;
    Node tail;
    
    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.cap = capacity;
        this.head = new Node(-1,-1);
        this.tail = new Node(-1,-1);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key); //Get the node
        remove(node); //remove form the LL.
        addToHead(node); //Add to the head of LL/
        return node.val; //return the node.
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            //exisisint element.
            Node node = map.get(key);
            node.val = value;
            remove(node);
            addToHead(node);
        }else{
            if(cap ==map.size()){ //capacity full
                //remove
                Node tailPrev = tail.prev;
                remove(tailPrev);
                //remove from map also.
                map.remove(tailPrev.key);
            }
            Node newNode = new Node(key,value);
            addToHead(newNode);
            map.put(key,newNode);
        }
    }

    public void remove(Node node){
        node.next.prev = node.prev;
        node.prev.next = node.next;
    }

    public void addToHead(Node node){
        node.next = head.next;
        node.prev = head;
        head.next = node;
        node.next.prev = node;
    }

}
