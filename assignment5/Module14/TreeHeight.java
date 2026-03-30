package Module14;

public class TreeHeight {

    Node root;

    int height(Node node) {
        if (node == null) return 0;

        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static void main(String[] args) {
        TreeHeight tree = new TreeHeight();

        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);

        System.out.println("Height: " + tree.height(tree.root));
    }
}
