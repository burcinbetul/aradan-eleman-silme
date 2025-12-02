public class LinkedList {
    private Node head;
    private Node tail;
    public LinkedList(){
        head = null;
        tail = null;
    }
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void removeTheMiddle(int index){
        if(head == null){
            System.out.println("The list is empty");
        }
        else if(head.next == null && index == 0){
            head = null;
            tail = null;
        }
        else if(head.next != null && index == 0){
            head = head.next;
        }
        else{
            int i = 0;
            Node temp = head;
            Node temp2 = head;
            while(temp != null){
                i++;
                temp2 = temp;
                temp = temp.next;
            }
            if(i == index){
                temp2.next = null;
                tail = temp2;
            }
            else{
                temp = head;
                temp2 = head;
                int j = 0;
                while(j != index){
                    temp2 = temp;
                    temp = temp.next;
                    j++;
                }
                temp2.next = temp.next;
            }

        }

    }
    public void print(){
        Node temp = head;
        if(head == null){
            System.out.println("The list is empty");
            return;
        }
        System.out.print("head->");
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("tail");
    }
}
