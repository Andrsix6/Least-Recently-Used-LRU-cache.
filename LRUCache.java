import java.util.HashMap;
import java.util.Map;

class LRUCache {
    // 1. Definimos o que é um "Nó" (a célula da nossa lista)
    class Node{
        int key, value;
        Node prev, next;
        Node(int k, int v) { this.key = k; this.value = v; }
    }

    private int capacity;
    private Map<Integer, Node> map;
    private Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        //Criamos dois nós vazios ("sentinelas") para marcar o início e o fim
        // Isso evita erros de "NullPointerException"
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            remove(node); // Tira de onde está...
            insertAtHead(node); // ... e coloca no topo (usado agora!)
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            remove(map.get(key)); // Se já existe, removemos o antigo
        }

        Node newNode = new Node(key, value);
        map.put(key, newNode);
        insertAtHead(newNode);

        // Se estourar o limite, expulsamos o mais velho (o que está antes do tail)
        if (map.size() > capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
    }
    
    // Métodos Auxiliares para manipular a "corrente" de nós

    private void remove(Node node) {
        // O vizinho de trás agora aponta para o vizinho da frente
        node.prev.next = node.next;
        // O vizinho da frente agora aponta para o vizinho de trás
        node.next.prev = node.prev;
    }

    private void insertAtHead(Node node) {
        // Coloca o nó entre o 'head' e o antigo 'primeiro'
        node.next = head.next;
        node.next.prev = node;
        head.next = node;
        node.prev = head;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
