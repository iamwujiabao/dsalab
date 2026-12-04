public class LibraryBST {

    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public LibraryBST() {
        root = null;
    }

    public static Node createNode(int x) {
        return new Node(x);
    }

    public void insert(int x) {
        root = insert(root, x);
    }

    private Node insert(Node node, int x) {
        if (node == null) return createNode(x);
        if (x < node.key) node.left = insert(node.left, x);
        else if (x > node.key) node.right = insert(node.right, x);
        else System.out.println("Duplicate ID " + x + " ignored.");
        return node;
    }

    public boolean search(int x) {
        Node cur = root;
        while (cur != null) {
            if (x == cur.key) return true;
            cur = (x < cur.key) ? cur.left : cur.right;
        }
        return false;
    }

    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    public void displayEven() {
        displayEven(root);
        System.out.println();
    }

    private void displayEven(Node node) {
        if (node == null) return;
        displayEven(node.left);
        if (node.key % 2 == 0) System.out.print(node.key + " ");
        displayEven(node.right);
    }

    public void delete(int x) {
        root = delete(root, x);
    }

    private Node delete(Node node, int x) {
        if (node == null) {
            System.out.println("ID " + x + " not found.");
            return null;
        }
        if (x < node.key) {
            node.left = delete(node.left, x);
        } else if (x > node.key) {
            node.right = delete(node.right, x);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node succ = node.right;
            while (succ.left != null) succ = succ.left;
            node.key = succ.key;
            node.right = delete(node.right, succ.key);
        }
        return node;
    }

    public static void main(String[] args) {
        LibraryBST tree = new LibraryBST();

        int[] ids = {50, 30, 70, 20, 40, 60, 80, 35, 45, 65};
        for (int id : ids) tree.insert(id);

        System.out.print("1. Inorder traversal: ");
        tree.inorder();

        System.out.println("2. Search:");
        for (int id : new int[]{40, 55}) {
            System.out.println("   Book " + id + (tree.search(id) ? " found." : " not found."));
        }

        System.out.print("3. Even book IDs: ");
        tree.displayEven();

        System.out.println("4. Deletions:");
        for (int id : new int[]{20, 60, 30}) {
            tree.delete(id);
            System.out.print("   After deleting " + id + ": ");
            tree.inorder();
        }
    }
}
