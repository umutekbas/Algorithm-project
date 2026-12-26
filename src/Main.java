public class Main {
    public static void main(String[] args) {
        StudentList studentList = new StudentList();  // Task-1: Beş öğrenciyi ekleyip silme, arama ve listeleme işlemlerini test ediyor.

        Student student = new Student(101, "Alex", "Software Engineering", 2.7, 30);
        studentList.addStudent(student);
        

        Student student2 = new Student(146, "Brad", "Software Engineering", 3.5, 60);
        studentList.addStudent(student2);
        
        Student student3 = new Student(712, "Charlie", "Computer Science", 1.6, 15);
        studentList.addStudent(student3);
        

        Student student4 = new Student(464, "Elizabeth", "Electrical Engineering", 2.4, 45);
        studentList.addStudent(student4);
        

        Student student5 = new Student(72, "Sophie", "Mechanical Engineering", 3.9, 90);
        studentList.addStudent(student5);

        studentList.removeStudent(146);

        Student foundStudent = studentList.findStudent(464);

        if (foundStudent != null) {
            System.out.println("Student found:" + foundStudent);
        } else {
            System.out.println("Student not found.");
        }

        studentList.printList();
        

        // task-2 kısmı 
        // -->
        RegistrationQueue registration_queue = new RegistrationQueue();  // Task-2: Sekiz talep ekleyip ilk üçünü çıkararak FIFO sırasını kontrol ediyor.

        RegistrationRequest request_1 = new RegistrationRequest(72, "CENG201",1001L);
        registration_queue.enqueue(request_1);

        
        RegistrationRequest request_2 = new RegistrationRequest(464, "CENG201", 1002L);
        registration_queue.enqueue(request_2);


        RegistrationRequest request_3 = new RegistrationRequest(712, "CENG201", 1003L);
        registration_queue.enqueue(request_3);


        RegistrationRequest request_4 = new RegistrationRequest(72, "MATH101",1004L);
        registration_queue.enqueue(request_4);


        RegistrationRequest request_5 = new RegistrationRequest(464, "SENG211",1005L);
        registration_queue.enqueue(request_5);


        RegistrationRequest request_6 = new RegistrationRequest(101, "CENG201",1006L);
        registration_queue.enqueue(request_6);


        RegistrationRequest request_7 = new RegistrationRequest(712, "MATH101",1007L);
        registration_queue.enqueue(request_7);  


        RegistrationRequest request_8 = new RegistrationRequest(464, "SENG211",1008L);
        registration_queue.enqueue(request_8);

        
        System.out.println("Processed:" + registration_queue.dequeue());
        System.out.println("Processed:" + registration_queue.dequeue());
        System.out.println("Processed:" + registration_queue.dequeue());
        // Kuyrukta kalan beş talebi ve kuyruk boyutunu yazdırıyor.(dequeue kısmından bahsdediyorum burda)

        
        registration_queue.printQueue();

        System.out.println("Size of registration queue: " + registration_queue.size());


        // task-3 ksımı
        // -->

        DropStack drop_stack = new DropStack();  // Beş bırakma kaydı ekleyip "peek" ve "pop" işlemleriyle "LIFO" sırasını test ediyor.

        DropRecord drop_record_1 = new DropRecord(101, "CENG201", 2001L);
        drop_stack.push(drop_record_1);

        DropRecord drop_record_2 = new DropRecord(464, "SENG211", 2002L);
        drop_stack.push(drop_record_2);

        DropRecord drop_record_3 = new DropRecord(712, "MATH101", 2003L);
        drop_stack.push(drop_record_3);

        DropRecord drop_record_4 = new DropRecord(72, "CENG201", 2004L);
        drop_stack.push(drop_record_4);

        DropRecord drop_record_5 = new DropRecord(464, "SENG211", 2005L);
        drop_stack.push(drop_record_5);


        System.out.println("Top of drop stack: " + drop_stack.peek());  // drop_stack'e bakıyor.

        System.out.println("Dropped:" + drop_stack.pop());  // drop_stack'dan çıkarıyor.
        System.out.println("Dropped:" + drop_stack.pop());

        drop_stack.printStack();


        // task-4 kısmı
        // -->
        UniversitySystem universitySystem = new UniversitySystem();  // Üç veri yapısını aynı sistemde kullanarak son testleri yapıyor.

        universitySystem.addStudent(student);
        universitySystem.addStudent(student2);
        universitySystem.addStudent(student3);
        universitySystem.addStudent(student4);
        universitySystem.addStudent(student5);

        Student student6 = new Student(904, "Alaz", "Software Engineering", 1.1, 10);
        Student student7 = new Student(847, "Mert", "Matemathics", 5.0, 100);
        Student student8 = new Student(505, "Ceren", "Electrical Engineering", 4.0, 80);
        Student student9 = new Student(316, "Melis", "Mechanical Engineering", 2.2, 50);
        Student student10 = new Student(418, "Büşra", "Software Engineering", 3.8, 70);

        universitySystem.addStudent(student6);
        universitySystem.addStudent(student7);
        universitySystem.addStudent(student8);
        universitySystem.addStudent(student9);
        universitySystem.addStudent(student10);

        universitySystem.addRegistrationRequest(  // Beş kayıt talebini sisteme ekliyor.
            new RegistrationRequest(904, "CENG201", 3001L));

        universitySystem.addRegistrationRequest(
            new RegistrationRequest(847, "MATH101", 3002L));

        universitySystem.addRegistrationRequest(
            new RegistrationRequest(505, "SENG211", 3003L));

        universitySystem.addRegistrationRequest(
            new RegistrationRequest(316, "CENG201", 3004L));

        universitySystem.addRegistrationRequest(
            new RegistrationRequest(418, "MATH101", 3005L));


        universitySystem.addDropRecord(new DropRecord(101, "CENG201", 4001L));  // İki ders bırakma kaydını sisteme ekliyor.

        universitySystem.addDropRecord(new DropRecord(464, "SENG211", 4002L));

        universitySystem.processRegistrationRequest();  // İlk dört talebi işliyor ve beşinci talep kuyrukta kalıyor.
        universitySystem.processRegistrationRequest();
        universitySystem.processRegistrationRequest();
        universitySystem.processRegistrationRequest();

        universitySystem.printSystemState();  // Son durumu yazdırıyor.
        universitySystem.Gpa_sort();  // Öğrencileri GPA'ya göre sıralayıp yazdırıyor.
    }

}