package q12;

class Node {
    int data;
    Node left, right;
    Node(int d) { data = d; }
}

public class BST {
    Node root;

    void insert(int data) { root = insertRec(root, data); }
    Node insertRec(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) root.left = insertRec(root.left, data);
        else root.right = insertRec(root.right, data);
        return root;
    }

    void inorder(Node node) { if (node != null) { inorder(node.left); System.out.print(node.data + " "); inorder(node.right); } }
    void preorder(Node node) { if (node != null) { System.out.print(node.data + " "); preorder(node.left); preorder(node.right); } }
    void postorder(Node node) { if (node != null) { postorder(node.left); postorder(node.right); System.out.print(node.data + " "); } }

    public static void main(String[] args) {
        BST tree = new BST();
        tree.insert(50); tree.insert(30); tree.insert(70);
        System.out.print("Inorder: "); tree.inorder(tree.root);
        System.out.print("\nPreorder: "); tree.preorder(tree.root);
        System.out.print("\nPostorder: "); tree.postorder(tree.root);
    }
}
