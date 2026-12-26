public class RegistrationQueue {
    private Node front;
    private Node rear;
    private int count;

    private static class Node {  // Her düğüm(Node) için bir kayıt talebi ve bir sonraki düğümün talebinii tuttar.
        private RegistrationRequest request;
        private Node next;

        private Node (RegistrationRequest request) {
            this.request = request;
        }
    }

    public void enqueue(RegistrationRequest request) {  // Yeni eklenen bir talebi sıranın sonuna ekler ve sıra boş ise düğümlerin sırasını ayarlar (ilk ve son).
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

    public RegistrationRequest dequeue() {  // Sıranıın başındaki talebi yazdırıp döndürür ve eğer sıra boşsa null döndürür.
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

    public void printQueue() {  // İlk talepten başlayarak ekrana yazdırır.
        Node curr = front;
        while (curr != null) {
            System.out.println(curr.request);
            curr = curr.next;
        }
    }

    public int size() {  // Sırada bekleyen talep sayısını döndürür.
        return count;
    }
}

