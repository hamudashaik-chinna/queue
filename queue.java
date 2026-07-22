import java.util.LinkedList;
import java.util.Queue;

public class BuiltInQueueDemo {
    public static void main(String[] args) {
        // Create a Queue using LinkedList
        Queue<Integer> queue = new LinkedList<>();

        // 1. Enqueue: Add elements to the rear of the queue
        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println("Queue after additions: " + queue);

        // 2. Peek: View the front element without removing it
        System.out.println("Front element (peek): " + queue.peek());

        // 3. Dequeue: Remove and return the front element
        int removedElement = queue.remove();
        System.out.println("Removed element: " + removedElement);
        System.out.println("Queue after removal: " + queue);

        // 4. Size: Check the number of elements
        System.out.println("Queue size: " + queue.size());

        // 5. IsEmpty: Check if the queue contains elements
        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}
