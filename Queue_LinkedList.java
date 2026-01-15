class QueueList {
    private Node front;
    private Node rear;

    public class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    // enqueue
    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " enqueue");
    }

    // dequeue
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is Empty");
            return -1;
        }

        int removed = front.data;
        front = front.next;

        if (front == null) rear = null;

        return removed;
    }

    // peek
    public int peek() {
        if (front == null) return -1;
        return front.data;
    }


    // print queue
    public void printQueue() {
        if (front == null) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("Queue: ");
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class Queue_LinkedList {
    public static void main(String[] args) {
        QueueList queuelist = new QueueList();
        queuelist.enqueue(10);
        queuelist.enqueue(20);
        queuelist.enqueue(30);
        queuelist.printQueue();
        System.out.println("Dequeue: "+queuelist.dequeue());
        queuelist.printQueue();
        System.out.println("Front Element: "+queuelist.peek());
        queuelist.enqueue(40);
        queuelist.enqueue(50);
        queuelist.printQueue();
        System.out.println("Dequeue: "+queuelist.dequeue());
        System.out.println("Dequeue: "+queuelist.dequeue());
        System.out.println("Dequeue: "+queuelist.dequeue());
        System.out.println("Dequeue: "+queuelist.dequeue());
        queuelist.printQueue();
    }
}
