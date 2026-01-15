class ddlist{
    Node head;
    Node tail;

    class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void removeFirst(){
        if(head == null){
            System.out.println("empty");
            return;
        }
        if(head== tail){
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }

    public void removeLast() {
        if (head == null) {
            System.out.println("empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        if (temp.data == value) {
            head = head.next;
            if (head != null) head.prev = null;
            System.out.println(value + " deleted.");
            return;
        }

        // Traverse to find node
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Value not found.");
            return;
        }

        // Update tail if last node is being deleted
        if (temp.next == null) {
            tail = temp.prev;
        }

        // Update links
        if (temp.next != null) temp.next.prev = temp.prev;
        if (temp.prev != null) temp.prev.next = temp.next;

        System.out.println(value + " deleted.");
    }

    public void deleteAfterValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        // find the node with given value
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Value not found");
            return;
        }

        // no next node to delete
        if (temp.next == null) {
            System.out.println("No next node exists");
            return;
        }

        System.out.println(temp.next.data + " deleted.");

        // deleting tail
        if (temp.next.next == null) {
            temp.next = null;
            tail = temp;
            return;
        }

        //deleting a middle node
        temp.next = temp.next.next;
        temp.next.prev = temp;
    }

    public void deleteBeforeValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        // find the node with given value
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Value not found");
            return;
        }

        // no previous node to delete
        if (temp.prev == null) {
            System.out.println("No previous node exists");
            return;
        }

        System.out.println(temp.prev.data + " deleted.");

        // deleting head (previous node is head)
        if (temp.prev.prev == null) {
            head = temp;
            temp.prev = null;
            return;
        }

        //deleting a middle node
        temp.prev = temp.prev.prev;
        temp.prev.next = temp;
    }

    public void reverseDLL() {
        System.out.println("Reverse DoublyList");
        Node current = head;
        Node temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }

        if (temp != null)
            head = temp.prev;
    }

    public int search(int key) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data == key) return index;
            temp = temp.next;
            index++;
        }
        return -1;
    }
    public void printForward() {
        Node currNode = head;
        System.out.println("Forward: ");
        while(currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }
    public void printBackward() {
        Node currNode = tail;
        System.out.println("Backward: ");
        while (currNode != null) {
            System.out.print(currNode.data + " <- ");
            currNode = currNode.prev;
        }
        System.out.println("null");
    }
}
public class MainDoublyList {
    public static void main(String[] args) {
      ddlist dl = new ddlist();
        dl.addFirst(15);
        dl.addFirst(10);
        dl.addFirst(5);
        dl.addLast(20);
        dl.addLast(25);
        dl.addLast(30);
        dl.addLast(35);
        dl.addLast(40);
        dl.addLast(45);
        dl.addLast(50);
        dl.addLast(55);


        dl.printForward();
        dl.printBackward();
        dl.removeFirst();
        dl.removeLast();
        dl.printForward();
        dl.printBackward();
        dl.deleteByValue(20);
        dl.printForward();
        dl.deleteAfterValue(40);
        dl.printForward();
        dl.deleteBeforeValue(15);
        dl.printForward();
        dl.reverseDLL();
        dl.printForward();
        System.out.println("Search value at index ["+dl.search(35)+"]");
    }
}
