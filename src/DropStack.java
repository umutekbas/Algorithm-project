public class DropStack {
    private Node top;

    private static class Node {  // Her düğüm bir tane ders bırakma kaydını turar.
        private DropRecord record;
        private Node next;

        private Node(DropRecord record) {
            this.record = record;
        }

    }
    public void push(DropRecord record) {  // Yenii kaydı Stack'in üstüne ekler.
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
    }
    public DropRecord pop() {  // en üsteki kaydı çıkarıp döndürür.
        if ( top == null) {
            return null;
        } else {
            DropRecord record = top.record;
            top = top.next;
            return record;
        }
    }
    public DropRecord peek() { // En üstteki kaydı gösterir.
        if ( top == null) {
            return null;
        } else {
            return top.record;
        }
    }
    public void printStack() {  // Kayıtları en yeniden eskiye doğru ekrana yazdırır.
        Node curr = top;
        while (curr != null) {
            System.out.println(curr.record);
            curr = curr.next;
        }
    }
}
