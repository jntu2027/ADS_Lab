// B-Tree Implementation (Insert Only)
class BTreeNode {
    int[] keys;             // Array of keys
    int t;                  // Minimum degree
    BTreeNode[] children;   // Array of child pointers
    int n;                  // Current number of keys
    boolean leaf;           // Is true when node is leaf

    // Constructor
    BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;
        this.keys = new int[2 * t - 1];
        this.children = new BTreeNode[2 * t];
        this.n = 0;
    }

    // Insert a new key into non-full node
    void insertNonFull(int k) {
        int i = n - 1;

        if (leaf) {
            // Shift keys greater than k
            while (i >= 0 && keys[i] > k) {
                keys[i + 1] = keys[i];
                i--;
            }
            keys[i + 1] = k;  // Insert the new key
            n++;
        } else {
            // Find child which will have new key
            while (i >= 0 && keys[i] > k)
                i--;

            if (children[i + 1].n == 2 * t - 1) {
                // If child is full, split it
                splitChild(i + 1, children[i + 1]);

                // After split, decide which child to insert into
                if (keys[i + 1] < k)
                    i++;
            }
            children[i + 1].insertNonFull(k);
        }
    }

    // Split the child y of this node
    void splitChild(int i, BTreeNode y) {
        BTreeNode z = new BTreeNode(y.t, y.leaf);
        z.n = t - 1;

        // Copy last (t-1) keys of y to z
        for (int j = 0; j < t - 1; j++)
            z.keys[j] = y.keys[j + t];

        // Copy the last t children of y to z if not leaf
        if (!y.leaf) {
            for (int j = 0; j < t; j++)
                z.children[j] = y.children[j + t];
        }

        y.n = t - 1; // Reduce number of keys in y

        // Create space for new child
        for (int j = n; j >= i + 1; j--)
            children[j + 1] = children[j];

        children[i + 1] = z; // Link new child

        // Move keys to make space for new key
        for (int j = n - 1; j >= i; j--)
            keys[j + 1] = keys[j];

        // Copy middle key of y to this node
        keys[i] = y.keys[t - 1];
        n++;
    }

    // Display function
    void traverse() {
        int i;
        for (i = 0; i < n; i++) {
            if (!leaf)
                children[i].traverse();
            System.out.print(keys[i] + " ");
        }
        if (!leaf)
            children[i].traverse();
    }
}

// --------------------------------------
// BTree class
class BTree {
    BTreeNode root;
    int t; // Minimum degree

    BTree(int t) {
        this.root = null;
        this.t = t;
    }

    // Insert a new key
    void insert(int k) {
        if (root == null) {
            root = new BTreeNode(t, true);
            root.keys[0] = k;
            root.n = 1;
        } else {
            if (root.n == 2 * t - 1) {
                BTreeNode s = new BTreeNode(t, false);
                s.children[0] = root;
                s.splitChild(0, root);

                int i = 0;
                if (s.keys[0] < k)
                    i++;
                s.children[i].insertNonFull(k);

                root = s;
            } else {
                root.insertNonFull(k);
            }
        }
    }

    void traverse() {
        if (root != null)
            root.traverse();
    }
}

// --------------------------------------
// Test main method
public class BTree_insert {
    public static void main(String[] args) {
        BTree t = new BTree(3); // B-Tree of order 3

        t.insert(10);
        t.insert(20);
        t.insert(5);
        t.insert(6);
        t.insert(12);
        t.insert(30);
        t.insert(7);
        t.insert(17);

        System.out.println("Traversal of the B-Tree:");
        t.traverse();
    }
}
