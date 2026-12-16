
package smartcity;

import java.util.LinkedList;

public class HashTable {

    private static class Node {
        String name;
        int index;

        Node(String name, int index) {
            this.name = name;
            this.index = index;
        }
    }

    private LinkedList<Node>[] table;
    private int size;
    private int collisions;

    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {

        table = new LinkedList[capacity];
        size = 0;
        collisions = 0;

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
    }

    // Hash function
    private int hashFunction(String name) {

        int hash = 0;

        for (int i = 0; i < name.length(); i++) {
            hash = hash + name.charAt(i);
        }

        return Math.abs(hash % table.length);
    }

    // Insert location
    public void insert(String name, int index) {

        int position = hashFunction(name);

        for (Node n : table[position]) {
            if (n.name.equals(name)) {
                n.index = index;
                return;
            }
        }

        if (!table[position].isEmpty()) {
            collisions++;
        }

        table[position].add(new Node(name, index));
        size++;
    }

    // Search location
    public int search(String name) {

        int position = hashFunction(name);

        for (Node n : table[position]) {
            if (n.name.equals(name)) {
                return n.index;
            }
        }

        return -1;
    }

    // Delete location
    public void delete(String name) {

        int position = hashFunction(name);

        for (Node n : table[position]) {
            if (n.name.equals(name)) {
                table[position].remove(n);
                size--;
                return;
            }
        }

        System.out.println("Location not found!");
    }

    // Display hash table
    public void display() {

        for (int i = 0; i < table.length; i++) {

            System.out.print("Bucket " + i + ": ");

            for (Node n : table[i]) {
                System.out.print(n.name + " (" + n.index + ") -> ");
            }

            System.out.println("null");
        }

        System.out.println("Collisions: " + collisions);
        System.out.println("Load Factor: " +
                (double) size / table.length);
    }
}
