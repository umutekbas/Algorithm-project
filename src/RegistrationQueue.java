public class RegistrationQueue {
    private Node front;
    private Node rear;
    private int count;

    private static class Node {
        private RegistrationRequest request;
        private Node next;

        private Node (RegistrationRequest request) {
            this.request = request;
        }
    }

    public void enqueue(RegistrationRequest request) {
        Node newNode = new Node(request);

        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
            
            
        }
        count++;
    }

    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest request = front.request;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return request;

    }

    public void printQueue() {
        Node curr = front;
        while (curr != null) {
            System.out.println(curr.request);
            curr = curr.next;
        }
    }

    public int size() {
        return count;
    }
}

