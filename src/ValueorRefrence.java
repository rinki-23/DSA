public class ValueorRefrence {
    public static void main(String[] args) {

        // call by value
        int x = 10;
        int y = x;
        System.out.println(x);
        System.out.println(y);
        y = 90;
        System.out.println(x);
        System.out.println(y);

        // call by refrence
        Node node1 = new Node(10);
        // we cannot create object, we create two references of one object
        Node node2 = node1;
        System.out.println(node1.data);
        System.out.println(node2.data);

        node2.data = 78;
        System.out.println(node1.data);
        System.out.println(node2.data);
    }
}
