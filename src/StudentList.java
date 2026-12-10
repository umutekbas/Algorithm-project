public class StudentList {
    private Node head;

    private static class Node {
        private Student student;
        private Node next;

        private Node(Student student) {
            this.student = student;


        }
       
    }
    public void addStudent(Student student) {  // Bu kod sayesinde yeni öğrenci listenin başına eklenir.
        Node newNode = new Node(student);
        newNode.next = head;
        head = newNode;

    }
    
    public void removeStudent(int id) {  // Listeden öğrenciyi çıkarır.
        if (head == null) {
            return;

        }

        if (head.student.getstudentId() == id) { // Listeden öğrenciyi çağırıyor.
            head = head.next;
            return;

        }

        Node current = head;

        while (current.next != null) {
            if (current.next.student.getstudentId() == id) {
                current.next = current.next.next;
                return;

            }
            
            current = current.next;

        }
    }

    public Student findStudent(int id) {  // ID'ye göre öğrenciyi arar.
        Node current = head;

        while (current != null) {
            if (current.student.getstudentId() == id) {
                return current.student;

            }

            current = current.next;
        }

        return null;


    }

    public void printList() {  // Listedeki öğrencilerin bilgileri çıktı edilir.
        Node current = head;

        while (current != null) {
            System.out.println(current.student);
            current = current.next;
        }
    }
}