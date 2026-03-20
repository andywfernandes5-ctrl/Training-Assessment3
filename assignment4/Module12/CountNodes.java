package Module12;

public class CountNodes {
    static int count(Node head) {
        int c = 0;
        Node temp = head;

        while (temp != null) {
            c++;
            temp = temp.next;
        }
        return c;
    }
}