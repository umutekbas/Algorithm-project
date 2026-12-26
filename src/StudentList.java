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

    public void Gpa_sort() {  // bu kod sayesinde "UniversitySystem" kod satırındaki kodla eşleşicek ve öğrencilerin GPA'lerini alabilicek bu şekilde, ayrıca "StudentList" dosyasında yazmamın sebebi ise sıralanıcak öğrenciler ve onları birbirine bağlayan "Node"lar bu dosyada bulunuyor.
        Node pass = head;
        while(pass != null){ // lsiteyi burada baştan başlıyarak sona doğru dolaşıyor.
            Node current = head;
            while (current.next != null){  // bu kısımda da "curret" ile "curent.nest" öğrencilireli karşılaştırılcak.
                if (current.student.getgpa() < current.next.student.getgpa()) {
                    Student temp = current.student;
                    current.student = current.next.student;
                    current.next.student = temp;
                }
                current = current.next;            
        }
        pass = pass.next;

    }
}
}