
package smartcitynetwork;

public class HashTable {

    private static class Node {
        Location location;
        Node next;

        Node(Location location) {
            this.location = location;
            this.next = null;
        }
    }

    private Node[] table;
    private int size;
    private int collisions;

    public HashTable() {
        table = new Node[31];
        size = 0;
        collisions = 0;
    }

    // Custom hash function
    private int hash(String name) {

        int hashValue = 0;

        for (int i = 0; i < name.length(); i++) {
            hashValue = (hashValue * 31
                    + name.charAt(i)) % table.length;
        }

        return Math.abs(hashValue);
    }

    // Insert location
    public void insert(Location location) {

        int index = hash(location.getName());

        Node current = table[index];

        while (current != null) {

            if (current.location.getName()
                    .equalsIgnoreCase(location.getName())) {
                return;
            }

            current = current.next;
        }

        if (table[index] != null) {
            collisions++;
        }

        Node newNode = new Node(location);

        newNode.next = table[index];
        table[index] = newNode;

        size++;
    }

    // Search location
    public Location search(String name) {

        int index = hash(name);

        Node current = table[index];

        while (current != null) {

            if (current.location.getName()
                    .equalsIgnoreCase(name)) {
                return current.location;
            }

            current = current.next;
        }

        return null;
    }

    // Delete location
    public boolean delete(String name) {

        int index = hash(name);

        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.location.getName()
                    .equalsIgnoreCase(name)) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Display hash table
    public void displayHashTable() {

        System.out.println("\n======= HASH TABLE =======");

        int totalCollisions = 0;

        for (int i = 0; i < table.length; i++) {

            System.out.print("Bucket " + i + ": ");

            Node current = table[i];

            int bucketCount = 0;

            while (current != null) {

                System.out.print(
                        current.location.getName() + " -> ");

                bucketCount++;
                current = current.next;
            }

            if (bucketCount > 1) {
                totalCollisions += bucketCount - 1;
            }

            System.out.println("NULL");
        }

        System.out.println("Total locations: " + size);
        System.out.println("Collisions: " + totalCollisions);

        System.out.println("==========================");
    }

    public int getSize() {
        return size;
    }

    public double getLoadFactor() {
        return (double) size / table.length;
    }

    public int getCollisions() {
        return collisions;
    }
}
