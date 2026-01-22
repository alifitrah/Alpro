import java.util.Scanner;

// Node class
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

// Binary Search Tree class
class BinarySearchTree {
    Node root;

    // Insert node
    void insert(int value) {
        root = insertRec(root, value);
    }

    Node insertRec(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }

        if (value < root.data)
            root.left = insertRec(root.left, value);
        else if (value > root.data)
            root.right = insertRec(root.right, value);

        return root;
    }

    // InOrder Traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // PreOrder Traversal
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // PostOrder Traversal
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
}

// Main class
public class BSTTraversal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();

        int choice;

        do {
            System.out.println("\n=== MENU BST & TRAVERSAL ===");
            System.out.println("1. Insert nilai ke BST");
            System.out.println("2. Tampilkan InOrder Traversal");
            System.out.println("3. Tampilkan PreOrder Traversal");
            System.out.println("4. Tampilkan PostOrder Traversal");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Masukkan nilai: ");
                    int value = input.nextInt();
                    bst.insert(value);
                    System.out.println("Nilai berhasil dimasukkan!");
                    break;

                case 2:
                    System.out.print("InOrder Traversal: ");
                    bst.inorder(bst.root);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("PreOrder Traversal: ");
                    bst.preorder(bst.root);
                    System.out.println();
                    break;

                case 4:
                    System.out.print("PostOrder Traversal: ");
                    bst.postorder(bst.root);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 5);

        input.close();
    }
}
