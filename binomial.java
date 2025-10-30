class Binomial_heap {
    class Node {
        int value, degree;
        Node parent, sibling, child;

        Node(int a) {
            this.value = a;
            this.degree = 0;
            this.parent = this.sibling = this.child = null;
        }
    }

    private Node root = null;

    private Node mergeHeap(Node h1, Node h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        Node head;
        Node tail;

        if (h1.degree <= h2.degree) {
            head = h1;
            h1 = h1.sibling;
        } else {
            head = h2;
            h2 = h2.sibling;
        }
        tail = head;

        while (h1 != null && h2 != null) {
            if (h1.degree <= h2.degree) {
                tail.sibling = h1;
                h1 = h1.sibling;
            } else {
                tail.sibling = h2;
                h2 = h2.sibling;
            }
            tail = tail.sibling;
        }

        if (h1 != null) tail.sibling = h1;
        if (h2 != null) tail.sibling = h2;

        return head;
    }

    // -------------------- LINK TWO BINOMIAL TREES --------------------
    private Node mergeTree(Node smaller, Node larger) {
        if (smaller.value > larger.value) {
            Node temp = smaller;
            smaller = larger;
            larger = temp;
        }

        larger.parent = smaller;
        larger.sibling = smaller.child;
        smaller.child = larger;
        smaller.degree++;
        return smaller;
    }

    // -------------------- UNION OF TWO HEAPS --------------------
    private Node UnionHeap(Node h1, Node h2) {
        Node newHead = mergeHeap(h1, h2);
        if (newHead == null) return null;

        Node prev = null;
        Node curr = newHead;
        Node next = curr.sibling;

        while (next != null) {
            // Case 1: Degrees differ or triple same-degree trees
            if (curr.degree != next.degree ||
                (next.sibling != null && next.sibling.degree == curr.degree)) {
                prev = curr;
                curr = next;
            }
            // Case 2: Merge trees of same degree
            else {
                if (curr.value <= next.value) {
                    curr.sibling = next.sibling;
                    curr = mergeTree(curr, next);
                } else {
                    if (prev == null) newHead = next;
                    else prev.sibling = next;
                    next = mergeTree(next, curr);
                    curr = next;
                }
            }
            next = curr.sibling;
        }

        return newHead;
    }

    // -------------------- INSERT --------------------
    public void insert(int val) {
        Node newNode = new Node(val);
        root = UnionHeap(root, newNode);
    }

    // -------------------- FIND MIN --------------------
    public Node findMin() {
        if (root == null) return null;

        Node y = null;
        Node x = root;
        int min = Integer.MAX_VALUE;

        while (x != null) {
            if (x.value < min) {
                min = x.value;
                y = x;
            }
            x = x.sibling;
        }
        return y;
    }

    // -------------------- DELETE MIN --------------------
    public void deleteMin() {
        if (root == null) return;

        Node prevMin = null;
        Node minNode = root;
        Node prev = null;
        Node curr = root;

        int min = root.value;

        while (curr != null) {
            if (curr.value < min) {
                min = curr.value;
                prevMin = prev;
                minNode = curr;
            }
            prev = curr;
            curr = curr.sibling;
        }

        // Remove minNode from root list
        if (prevMin == null) root = minNode.sibling;
        else prevMin.sibling = minNode.sibling;

        // Reverse minNode's child list
        Node child = minNode.child;
        Node revChild = null;
        while (child != null) {
            Node next = child.sibling;
            child.sibling = revChild;
            child.parent = null;
            revChild = child;
            child = next;
        }

        // Union with reversed children
        root = UnionHeap(root, revChild);
    }

    // -------------------- DELETE SPECIFIC KEY --------------------
    public void delete(int key) {
        Node node = search(root, key);
        if (node == null) {
            System.out.println("Key not found: " + key);
            return;
        }

        // Decrease value to -∞ (simulate)
        node.value = Integer.MIN_VALUE;
        Node parent = node.parent;

        // Bubble up to root
        while (parent != null && node.value < parent.value) {
            int temp = node.value;
            node.value = parent.value;
            parent.value = temp;
            node = parent;
            parent = node.parent;
        }

        // Delete min (which will now be our node)
        deleteMin();
    }
    // -------------------- FIND MIN --------------------
    // -------------------- SEARCH --------------------
    private Node search(Node root, int key) {
        if (root == null) return null;
        if (root.value == key) return root;

        Node res = search(root.child, key);
        if (res != null) return res;
        return search(root.sibling, key);
    }

    public boolean search(int key) {
        return search(root, key) != null;
    }

    // -------------------- PRINT HEAP --------------------
    public void printHeap() {
        System.out.println("Current Binomial Heap:");
        printTree(root);
        System.out.println("\n-------------------------");
    }

    private void printTree(Node h) {
        while (h != null) {
            System.out.print(h.value + " ");
            if (h.child != null) {
                System.out.print("[ ");
                printTree(h.child);
                System.out.print("] ");
            }
            h = h.sibling;
        }
    }
}

// -------------------- DRIVER CODE --------------------
public class binomial {
    public static void main(String[] args) {
        Binomial_heap bh = new Binomial_heap();

        bh.insert(10);
        bh.insert(20);
        bh.insert(5);
        bh.insert(30);
        bh.insert(2);
        bh.insert(40);

        bh.printHeap();

        System.out.println("Min: " + bh.findMin().value);

        System.out.println("\nDeleting minimum...");
        bh.deleteMin();
        bh.printHeap();

        System.out.println("\nDeleting 20...");
        bh.delete(20);
        bh.printHeap();

        System.out.println("Searching 30: " + bh.search(30));
        System.out.println("Searching 50: " + bh.search(50));
    }
}
