public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;

    }

    public int getstudentId() {
        return studentId;
        
    }
    
    public String getName() {
        return name;

    }

    public String getdepartment() {
        return department;

    }

    public double getgpa() {
        return gpa;

    }

    public int getCompletedCredits() {
        return completedCredits;

    }

    @Override 
    public String toString() {
        return "Student ID: " + studentId + ", Name: " + name + ", Department: " + department + ", GPA: " + gpa + ", CompletedCredits: " + completedCredits;
    }

    }
