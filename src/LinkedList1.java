class Node{
    public int data;
    public Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class LinkedList1 {
    public static void main(String[] args) {
        // creation of ist node
        Node node1 = new Node(10);
        System.out.println(node1.data);
        System.out.println(node1.next);

        // creation of 2nd node
        Node node2 = new Node(30);
        // for linking (reference of 2nd node is given to next of ist node)
        node1.next = node2;
        System.out.println(node2.data);
        System.out.println(node1.next.data);
        System.out.println(node1.next);

        // creation of 3rd node
        Node node3 = new Node(90);
        // linking
        node2.next = node3;  // or node1.next.next = node3;
        System.out.println(node1.next.next.data);

    }
}
