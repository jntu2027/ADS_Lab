class Node {
    int val;
    Node leftChild;
    Node rightChild;
    int s = 0;

    Node(int v) {
        this.val = v;
    }
}

class leftist {
    Node root = null;

    private int s_value(Node n) {
        if (n == null)
            return 0;

        n.s = Math.min(s_value(n.leftChild), s_value(n.rightChild)) + 1;
        return n.s;
    }

    private void swap(Node a) {
        Node temp = a.leftChild;
        a.leftChild = a.rightChild;
        a.rightChild = temp;
    }

    private Node merge(Node heap1, Node heap2) {
        if (heap1 == null)
            return heap2;
        if (heap2 == null)
            return heap1;

        if (heap1.val < heap2.val) {
            heap1.rightChild = merge(heap1.rightChild, heap2);
            s_value(heap1);
            if (s_value(heap1.leftChild) < s_value(heap1.rightChild)) {
                swap(heap1);
            }
            return heap1;
        } else {
            heap2.rightChild = merge(heap1, heap2.rightChild);
            s_value(heap2);
            if (s_value(heap2.leftChild) < s_value(heap2.rightChild)) {
                swap(heap2);
            }
            return heap2;
        }
    }

    public void insert(int a) {
        Node n = new Node(a);
        root = merge(root, n);
    }

    public int deleteMin() {
        if (root == null)
            return -1;
        int temp = root.val;
        root = merge(root.leftChild, root.rightChild);
        return temp;
    }

    // ✅ New Delete Function — deletes a node by its value
    public boolean delete(int value) {
        if (root == null) {
            System.out.println("Heap is empty!");
            return false;
        }

        // Helper recursive call
        root = deleteNode(root, value);

        if (root == null)
            System.out.println("Deleted " + value + " (heap may now be empty)");
        else
            System.out.println("Deleted " + value);
        return true;
    }

    // Recursive function to find and delete a node by value
    private Node deleteNode(Node node, int value) {
        if (node == null)
            return null;

        if (node.val == value) {
            // Merge its left and right subtrees to remove this node
            return merge(node.leftChild, node.rightChild);
        }

        // Search in left and right recursively
        node.leftChild = deleteNode(node.leftChild, value);
        node.rightChild = deleteNode(node.rightChild, value);

        // Recalculate s-value and fix structure
        s_value(node);
        if (s_value(node.leftChild) < s_value(node.rightChild))
            swap(node);

        return node;
    }

    public void prin(Node r) {
        if (r == null) {
            System.out.print("null ");
            return;
        }

        System.out.print(r.val + " [ ");
        prin(r.leftChild);
        prin(r.rightChild);
        System.out.print(" ] ");
    }
}

public class leftist_heap {
    public static void main(String[] args) {
        leftist h = new leftist();

        System.out.println("Inserting elements...");
        h.insert(14);
        h.insert(7);
        h.insert(25);
        h.insert(10);
        h.insert(30);
        h.insert(2);

        System.out.println("\nTree after insertions:");
        h.prin(h.root);

        System.out.println("\n\nDeleting 10...");
        h.delete(10);
        h.prin(h.root);

        System.out.println("\n\nDeleting 7...");
        h.delete(7);
        h.prin(h.root);

        System.out.println("\n\nDeleting non-existing 100...");
        h.delete(100);
        h.prin(h.root);

        System.out.println("\n\nDeleting minimum element...");
        h.deleteMin();
        h.prin(h.root);
    }
}
