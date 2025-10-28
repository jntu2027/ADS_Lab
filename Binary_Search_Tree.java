import java.util.Scanner;

class Node {
    int val;
    Node leftNode;
    Node rightNode;

    Node(int a) {
        this.val = a;
        this.leftNode = null;
        this.rightNode = null;
    }
}

class Tree {
    Node root = null;

    void insert(int a) {
        if (root == null) {
            root = new Node(a);
        } else {
            Node temp = root;
            while (temp != null) {
                if (temp.val > a) {
                    if (temp.leftNode != null) {
                        temp = temp.leftNode;
                    } else {
                        temp.leftNode = new Node(a);
                    }
                } else if (temp.val < a) {
                    if (temp.rightNode != null) {
                        temp = temp.rightNode;
                    } else {
                        temp.rightNode = new Node(a);
                    }
                } else {
                    return;
                }
            }
        }
    }

    Boolean search(int a) {
        Node temp = root;
        while (temp != null) {
            if (temp.val > a) {
                if (temp.leftNode != null) {
                    temp = temp.leftNode;
                } else {
                    return false;
                }
            } else if (temp.val < a) {
                if (temp.rightNode != null) {
                    temp = temp.rightNode;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    void delete(int a) {
        root = deleteNode(a, root);
    }

    private Node deleteNode(int a, Node r) {
        if (r == null)
            return null;

        if (r.val > a)
            r.leftNode = deleteNode(a, r.leftNode);
        else if (r.val < a)
            r.rightNode = deleteNode(a, r.rightNode);
        else {
            if (r.leftNode == null && r.rightNode == null) {
                return null;
            }
            else if (r.leftNode == null)
                r = r.rightNode;
            
            else if (r.rightNode == null)
                r = r.rightNode;
            else{
                int temp = finMin(r.rightNode);
                r.val = temp;
                deleteNode(temp, r.rightNode);
            }
        }
        return r;
    }

    private int finMin(Node r){
        while (r.leftNode != null) {
            r = r.leftNode;
        }
        return r.val;
    }

    void print() {
        prints(root);
    }

    private void prints(Node r){
        if (r == null) {
        System.out.print(" null ");
        return;
        }

        System.out.print(r.val + " [ ");
        prints(r.leftNode);
        prints(r.rightNode);
        System.out.print(" ] ");
        
    }
}

public class Binary_Search_Tree {
    public static void main(String argv[]) {

        int v = 0;
        Scanner sc = new Scanner(System.in);
        Tree t= new Tree();
        System.out.println("Enter :\n1. Insert\n2. Search\n3. Delete\n4. Print\n5. Exit");
    
        System.out.print("Enter the operation:\t");
        v = sc.nextInt();
        while (1 <= v && v <= 4) {
            if (v == 1){
                System.out.print("Enter value to insert:\t");
                t.insert(sc.nextInt());
            }
            else if (v == 2){
                System.out.print("Enter value to Search:\t");
                System.out.println(t.search(sc.nextInt()));
            }
            else if(v == 3){
                System.out.print("Enter value to Delete:\t");
                t.delete(sc.nextInt());
            } 
            else if(v == 4){
                t.print();
                System.out.println();
            }
            System.out.print("Enter the next operation:\t");
            v = sc.nextInt();
        }
        sc.close();
    }
}