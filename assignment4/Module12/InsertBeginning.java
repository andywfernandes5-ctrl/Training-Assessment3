package Module12;

public class InsertBeginning {
    static Node insert(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }
}