class QueueArr {
    private int[] arr;
    private int size;
    private int front;
    private int rear;

    public QueueArr(int capacity) {
        arr = new int[capacity];
        size = 0;
        front = 0;
        rear = -1;
    }

    // enqueue
    public void enqueue(int value) {
        if (size == arr.length) {
            resize();
        }
        rear++;
        arr[rear] = value;
        size++;

        System.out.println(value + " enqueue");
    }

    // dequeue
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        int removed = arr[front];

        // shifting
        for (int i = 0; i < rear; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        size--;
        return removed;
    }

    // peek
    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arr[front];
    }

    // check empty
    public boolean isEmpty() {
        return size == 0;
    }

    // resize
    private void resize() {
        int newSize = arr.length * 2;
        int[] newArr = new int[newSize];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
        System.out.println("Queue resized to " + newSize);
    }

    public int findMax() {
        int max = Integer.MIN_VALUE;
        while (!isEmpty()) {
            int val = dequeue();
            if (val > max) max = val;
        }
        return max;
    }

    // print
    public void printQueue() {
        System.out.print("Queue: ");
        for (int i = 0; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
public class Queue_Array {
    public static void main(String[] args) {
    QueueArr queueArr = new QueueArr(3);
        queueArr.enqueue(10);
        queueArr.enqueue(20);
        queueArr.enqueue(30);
        queueArr.printQueue();
        queueArr.enqueue(40);
        queueArr.printQueue();
        System.out.println("Dequeue: "+queueArr.dequeue());
        queueArr.printQueue();
        System.out.println("Front Element: "+queueArr.peek());
        System.out.println("Maximum element in queue: " + queueArr.findMax());
    }
}
