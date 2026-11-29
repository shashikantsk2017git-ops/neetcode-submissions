class LRUCache {
    Node head;
    Node tail;
    int capacity;
    Map<Integer, Node> map;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = map.get(key);
        if(node == null) {
            return -1;
        }
        deleteNode(node);
        insertNode(key, node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            deleteNode(map.get(key));
        }
        if(map.size() == capacity) {
            deleteNode(tail.prev);
        }
        insertNode(key, new Node(key, value));
    }

    private void insertNode(int key, Node node) {
        map.put(key, node);
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

    }

    private void deleteNode(Node node) {
        map.remove(node.key);
        node.prev.next = node.next;
        node.next.prev = node.prev;

    }
}

class Node {
    Node prev;
    int key;
    int val;
    Node next;

    public Node(int key, int value) {
        this.val = value;
        this.key = key;
    }
}
