public class Main {
    public static void main(String[] args) {
        StudentList studentList = new StudentList();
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
    }

}