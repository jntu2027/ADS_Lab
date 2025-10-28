import java.util.*;

class Dictionary<K, V> {

    private class Pair {
        K key;
        V value;
        Pair(K k, V v) {
            key = k;
            value = v;
        }
    }

    private LinkedList<Pair>[] table;
    private int capacity;
    private int size;

    public Dictionary(int capacity) {
        this.capacity = capacity;
        table = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        size = 0;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void insert(K key, V value) {
        int index = hash(key);
        for (Pair pair : table[index]) {
            if (pair.key.equals(key)) {
                pair.value = value;
                return;
            }
        }
        table[index].add(new Pair(key, value));
        size++;
    }

    public V search(K key) {
        int index = hash(key);
        for (Pair pair : table[index]) {
            if (pair.key.equals(key)) {
                return pair.value;
            }
        }
        return null;
    }

    public boolean delete(K key) {
        int index = hash(key);
        Iterator<Pair> iterator = table[index].iterator();
        while (iterator.hasNext()) {
            Pair pair = iterator.next();
            if (pair.key.equals(key)) {
                iterator.remove();
                size--;
                return true;
            }
        }
        return false;
    }

    public void display() {
        System.out.println("\nDictionary contents:");
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");
            for (Pair pair : table[i]) {
                System.out.print("(" + pair.key + " : " + pair.value + ") ");
            }
            System.out.println();
        }
    }
}

public class hashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dictionary<String, String> dict = new Dictionary<>(5);

        while (true) {
            System.out.println("\n--- Dictionary Menu ---");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Delete");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter key: ");
                    String key = sc.nextLine();
                    System.out.print("Enter value: ");
                    String value = sc.nextLine();
                    dict.insert(key, value);
                    System.out.println("Inserted successfully!");
                    break;

                case 2:
                    System.out.print("Enter key to search: ");
                    key = sc.nextLine();
                    String result = dict.search(key);
                    if (result != null)
                        System.out.println("Value: " + result);
                    else
                        System.out.println("Key not found!");
                    break;

                case 3:
                    System.out.print("Enter key to delete: ");
                    key = sc.nextLine();
                    if (dict.delete(key))
                        System.out.println("Deleted successfully!");
                    else
                        System.out.println("Key not found!");
                    break;

                case 4:
                    dict.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
