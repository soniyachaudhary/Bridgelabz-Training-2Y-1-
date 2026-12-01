package Queue;
class MyHashMap {
    class Node {
        int key, value;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    java.util.LinkedList<Node>[] bucket;

    MyHashMap() {
        bucket = new java.util.LinkedList[10];

        for (int i = 0; i < 10; i++) {
            bucket[i] = new java.util.LinkedList<>();
        }
    }

    int hash(int key) {
        return key % 10;
    }

    void put(int key, int value) {
        int index = hash(key);

        for (Node node : bucket[index]) {
            if (node.key == key) {
                node.value = value;
                return;
            }
        }

        bucket[index].add(new Node(key, value));
    }

    int get(int key) {
        int index = hash(key);

        for (Node node : bucket[index]) {
            if (node.key == key) {
                return node.value;
            }
        }

        return -1;
    }
}

public class ImplementedHashmap {
    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();

        map.put(1, 100);
        map.put(2, 200);

        System.out.println(map.get(1));
        System.out.println(map.get(2));
    }
}