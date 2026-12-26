public class UniversitySystem {
    private StudentList studentList;
    private DropStack dropStack;
    private RegistrationQueue registrationQueue;

    public UniversitySystem() {
        studentList = new StudentList();
        dropStack = new DropStack();
        registrationQueue = new RegistrationQueue();
    }

    public void addStudent(Student student){
        studentList.addStudent(student);

    }

    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    public void processRegistrationRequest() {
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

    public void printSystemState() {
        System.out.println("Student:");
        studentList.printList();

        System.out.println("wiating requests:");
        registrationQueue.printQueue();

        System.out.println("Drp recordss");
        dropStack.printStack();

    }

    public void Gpa_sort() {
        studentList.Gpa_sort();
        System.out.println(" student sorted by GPA");
        studentList.printList();
    }
}

