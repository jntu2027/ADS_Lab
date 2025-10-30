import java.util.Scanner;

// Node class for Red-Black Tree
class Node {
    int data;
    Node parent, left, right;
    boolean color; // true = Red, false = Black

    Node(int data) {
        this.data = data;
        color = true; // New nodes are always red initially
        left = right = parent = null;
    }
}

// Main Red-Black Tree class
class RedBlackTree {
    private Node root;
    private final Node NIL; // Sentinel NIL node for simplicity

    RedBlackTree() {
        NIL = new Node(0);
        NIL.color = false; // NIL is black
        root = NIL;
    }

    // Left Rotate
    private void leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        if (y.left != NIL)
            y.left.parent = x;

        y.parent = x.parent;
        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    // Right Rotate
    private void rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        if (y.right != NIL)
            y.right.parent = x;

        y.parent = x.parent;
        if (x.parent == null)
            root = y;
        else if (x == x.parent.right)
            x.parent.right = y;
        else
            x.parent.left = y;

        y.right = x;
        x.parent = y;
    }

    // Insert a node
    public void insert(int data) {
        Node newNode = new Node(data);
        newNode.left = newNode.right = NIL;

        Node y = null;
        Node x = root;

        while (x != NIL) {
            y = x;
            if (newNode.data < x.data)
                x = x.left;
            else
                x = x.right;
        }

        newNode.parent = y;
        if (y == null)
            root = newNode;
        else if (newNode.data < y.data)
            y.left = newNode;
        else
            y.right = newNode;

        // Fix violations
        insertFix(newNode);
    }

    // Fix Red-Black properties after insertion
    private void insertFix(Node k) {
        while (k.parent != null && k.parent.color == true) {
            if (k.parent == k.parent.parent.left) {
                Node u = k.parent.parent.right;
                if (u.color == true) { // Case 1: Uncle is red
                    k.parent.color = false;
                    u.color = false;
                    k.parent.parent.color = true;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) { // Case 2: Triangle
                        k = k.parent;
                        leftRotate(k);
                    }
                    // Case 3: Line
                    k.parent.color = false;
                    k.parent.parent.color = true;
                    rightRotate(k.parent.parent);
                }
            } else {
                Node u = k.parent.parent.left;
                if (u.color == true) {
                    k.parent.color = false;
                    u.color = false;
                    k.parent.parent.color = true;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        k = k.parent;
                        rightRotate(k);
                    }
                    k.parent.color = false;
                    k.parent.parent.color = true;
                    leftRotate(k.parent.parent);
                }
            }
        }
        root.color = false; // Root is always black
    }

    // Find the node with minimum value
    private Node minimum(Node node) {
        while (node.left != NIL)
            node = node.left;
        return node;
    }

    // Replace nodes during delete
    private void transplant(Node u, Node v) {
        if (u.parent == null)
            root = v;
        else if (u == u.parent.left)
            u.parent.left = v;
        else
            u.parent.right = v;
        v.parent = u.parent;
    }

    // Delete a node
    public void delete(int data) {
        Node z = searchNode(root, data);
        if (z == NIL) {
            System.out.println("Key not found!");
            return;
        }

        Node y = z;
        Node x;
        boolean yOriginalColor = y.color;

        if (z.left == NIL) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == NIL) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yOriginalColor = y.color;
            x = y.right;
            if (y.parent == z)
                x.parent = y;
            else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }
            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.color = z.color;
        }

        if (yOriginalColor == false)
            deleteFix(x);

        System.out.println(data + " deleted successfully!");
    }

    // Fix Red-Black Tree after deletion
    private void deleteFix(Node x) {
        while (x != root && x.color == false) {
            if (x == x.parent.left) {
                Node w = x.parent.right;
                if (w.color == true) {
                    w.color = false;
                    x.parent.color = true;
                    leftRotate(x.parent);
                    w = x.parent.right;
                }
                if (w.left.color == false && w.right.color == false) {
                    w.color = true;
                    x = x.parent;
                } else {
                    if (w.right.color == false) {
                        w.left.color = false;
                        w.color = true;
                        rightRotate(w);
                        w = x.parent.right;
                    }
                    w.color = x.parent.color;
                    x.parent.color = false;
                    w.right.color = false;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                Node w = x.parent.left;
                if (w.color == true) {
                    w.color = false;
                    x.parent.color = true;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }
                if (w.right.color == false && w.left.color == false) {
                    w.color = true;
                    x = x.parent;
                } else {
                    if (w.left.color == false) {
                        w.right.color = false;
                        w.color = true;
                        leftRotate(w);
                        w = x.parent.left;
                    }
                    w.color = x.parent.color;
                    x.parent.color = false;
                    w.left.color = false;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        x.color = false;
    }

    // Search for a node
    public boolean search(int data) {
        Node result = searchNode(root, data);
        return result != NIL;
    }

    private Node searchNode(Node node, int data) {
        while (node != NIL && data != node.data) {
            if (data < node.data)
                node = node.left;
            else
                node = node.right;
        }
        return node;
    }

    // Inorder traversal
    public void inorder() {
        inorderHelper(root);
        System.out.println();
    }

    private void inorderHelper(Node node) {
        if (node != NIL) {
            inorderHelper(node.left);
            System.out.print(node.data + (node.color ? "(R) " : "(B) "));
            inorderHelper(node.right);
        }
    }
}

// Driver Code
public class Red_Black {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RedBlackTree tree = new RedBlackTree();

        while (true) {
            System.out.println("\n--- Red-Black Tree Operations ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Display (Inorder)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    tree.insert(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    tree.delete(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter key to search: ");
                    int key = sc.nextInt();
                    System.out.println(tree.search(key)
                            ? "Key found in the tree!"
                            : "Key not found!");
                    break;
                case 4:
                    System.out.println("Inorder Traversal (with colors):");
                    tree.inorder();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
