package Module15;

class BSTNode {
    int data;
    BSTNode left, right;

    BSTNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTOperations {

    BSTNode root;

    BSTNode insert(BSTNode root, int key) {
        if (root == null) return new BSTNode(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else
            root.right = insert(root.right, key);

        return root;
    }

    boolean search(BSTNode root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;

        return key < root.data ?
                search(root.left, key) :
                search(root.right, key);
    }

    int findMin(BSTNode root) {
        while (root.left != null)
            root = root.left;
        return root.data;
    }

    int findMax(BSTNode root) {
        while (root.right != null)
            root = root.right;
        return root.data;
    }

    BSTNode delete(BSTNode root, int key) {
        if (root == null) return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            root.data = findMin(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    boolean isBST(BSTNode root, int min, int max) {
        if (root == null) return true;

        if (root.data <= min || root.data >= max)
            return false;

        return isBST(root.left, min, root.data) &&
                isBST(root.right, root.data, max);
    }

    public static void main(String[] args) {
        BSTOperations tree = new BSTOperations();

        tree.root = tree.insert(tree.root, 50);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 70);

        System.out.println("Search 30: " + tree.search(tree.root, 30));
        System.out.println("Min: " + tree.findMin(tree.root));
        System.out.println("Max: " + tree.findMax(tree.root));

        tree.root = tree.delete(tree.root, 30);

        System.out.println("Is BST: " + tree.isBST(tree.root, Integer.MIN_VALUE, Integer.MAX_VALUE));
    }
}