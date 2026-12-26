public class UniversitySystem {  // öğrenci listesini, kayıt sırasını ve ders bırakma yığınını bir arya getirir.
    private StudentList studentList;
    private DropStack dropStack;
    private RegistrationQueue registrationQueue;

    public UniversitySystem() {  // sistemin kullanıcağı üç veri yapısını oluşturur.
        studentList = new StudentList();
        dropStack = new DropStack();
        registrationQueue = new RegistrationQueue();
    }

    public void addStudent(Student student){  // öğrenciyi bağlı listeye ekler.
        studentList.addStudent(student);

    }

    public void addRegistrationRequest(RegistrationRequest request) {  // kayıt talebiini sıranın sonuda ekler
        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {  // Ders bırakma kaydını yığının başına ekler.
        dropStack.push(record);
    }

    public void processRegistrationRequest() {  // ilk labebi sıradan çıkarır ve öğrenciyi ID ile arayop sonucu yazdırır.
         RegistrationRequest request = registrationQueue.dequeue();

         if (request == null) {
            System.out.println("No registrstion request to process");
            return;
         }
         
         Student student = studentList.findStudent(request.getStudentId());
         if (student== null){
            System.out.println("studen not found..");
         } else {
            System.out.println("Registraıton request procesed for student: " + student.getName());
         }
         
    }

    public void printSystemState() {  // Öğrencileri, bekleme taleplerini ve bırakma kayıtlaarını ekrana yazdırır.
        System.out.println("Student:");
        studentList.printList();

        System.out.println("wiating requests:");
        registrationQueue.printQueue();

        System.out.println("Drp recordss");
        dropStack.printStack();

    }

    public void Gpa_sort() {  // öğrenci listesini GPA'ya göre sıraya sokar ve sonucu yaazdırır.
        studentList.Gpa_sort();
        System.out.println(" student sorted by GPA");
        studentList.printList();
    }
}

