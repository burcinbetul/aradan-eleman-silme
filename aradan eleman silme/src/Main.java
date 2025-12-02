//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.add(5);
        ll.add(6);
        ll.add(7);
        ll.add(8);
        ll.add(9);
        ll.print();
        ll.removeTheMiddle(5); //remove the 5. element
        ll.print();
    }
}
/*head->2->3->4->5->6->7->8->9->tail
head->2->3->4->5->6->8->9->tail*/