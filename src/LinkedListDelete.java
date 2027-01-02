public class LinkedListDelete {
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


    // delete from begining
    public void deleteFromBegining(){
      if(head == null){
          System.out.println("List is empty !! no nodes to delete");
          return;
      }
      head = head.next;

    }

    // delete from end
    public void deleteFromEnd(){
        Node temp = head;
        if(head == null){
            System.out.println("list is empty !! no nodes is delete");
            return;
        }
        // check if it contains only one node
        if(head.next == null){
            head = null;
            return;
        }
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
    }

    // delete at specific position
    public void deleteFromSpecificPosition(int position){
        if(head == null){
            System.out.println("list is empty !! no nodes is delete");
            return;
        }
        if(position <= 0){
            System.out.println("Invalid Position");
            return;
        }
        if(position == 1){
            head = null;
            return;
        }
        Node temp = head;
        for(int i = 1; i<position-1 && temp != null; i++){
            temp = temp.next;
            if(temp == null || temp.next == null){
                System.out.println("Position is out of bound !!");
                return;
            }
        }
        temp.next = temp.next.next;

    }

    public boolean searchData(int data){
        Node temp = head;
        while(temp != null){
            if(temp.data == data){
                return true;
            }
            temp = temp.next;
        }
        return false;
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
        LinkedListDelete delete = new LinkedListDelete();

        delete.insertAtBegining(10);
        delete.insertAtBegining(20);
        delete.insertAtBegining(50);


        delete.printData();

        delete.deleteFromBegining();
        delete.printData();

        delete.deleteFromEnd();
        delete.printData();

        delete.insertAtBegining(40);
        delete.insertAtBegining(60);
        delete.printData();

        delete.deleteFromSpecificPosition(2);
        delete.printData();

        System.out.println(delete.searchData(90));


    }
}
