public class LinkedListInsert {

    Node head = null;

    public void insertAtBegining(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // insert at end
    public void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void insertAtSpecificPosition(int position, int data){
        Node newNode = new Node(data);
        Node temp = head;
        if(temp == null){
            System.out.println("Invalid Position");
            return;
        }
        if(position <= 0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            newNode.next = head;
            head = newNode;
            return;
        }

        for(int i = 1; i<position-1; i++){
            if(temp == null){
                System.out.println("Invalid Position");
                return;
            }
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void printData(){
        Node temp = head;
        if(temp==null){
            System.out.println("Linked list is empty");
            return;
        }
        while(temp != null){
            if(temp.next == null){
                System.out.print(temp.data);
            }else {
                System.out.print(temp.data + " => ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedListInsert insert = new LinkedListInsert();
        insert.insertAtBegining(10);
        insert.insertAtBegining(20);
        insert.insertAtSpecificPosition(1, 5);
        insert.insertAtSpecificPosition(0,2);
        insert.insertAtSpecificPosition(2, 15);
        insert.insertAtEnd(40);
        insert.insertAtEnd(50);
        insert.printData();
    }
}
