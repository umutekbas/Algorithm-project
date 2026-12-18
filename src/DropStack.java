public class DropStack {
    private Node top;

    private static class Node {
        private DropRecord record;
        private Node next;

        private Node(DropRecord record) {
            this.record = record;
        }

    }
    public void push(DropRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }
    public DropRecord pop() {
        if ( top == null) {
            return null;
        } else {
            DropRecord record = top.record;
            top = top.next;
            return record;
        }
    }
    public DropRecord peek() {
        if ( top == null) {
            return null;
        } else {
            return top.record;
        }
    }
    public void printStack() {
        Node curr = top;
        while (curr != null) {
            System.out.println(curr.record);
            curr = curr.next;
        }
    }
}
