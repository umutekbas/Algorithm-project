public class Student {  // Bir öğrencinin ID, ad, bölüm, ve tamamladığı kredi bilgilerini tutar.
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {  // DIşarıdan gelen öğrneci bilgilerini nesnenin alanına kaydeder.
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;

    }

    public int getstudentId() { // öğrencinin ID'sini döndürür.
        return studentId;
        
    }
    
    public String getName() {  // Öğrencinin adını döndürür.
        return name;

    }

    public String getdepartment() {  // Öğrencinin bölümünü döndürür.
        return department;

    }

    public double getgpa() {  // Öğrencinin GPA değerini döndürür ve sıralamada bu döndürdüğü değer kullanılır.
        return gpa;

    }

    public int getCompletedCredits() {  // öğrencinin tamamladığı kredi sayısını döndürür.
        return completedCredits;

    }

    @Override   // öğrencinin bilgilerini ekraanda okunabilicek bir metne dönüştürür. 
    public String toString() {
        return "Student ID: " + studentId + ", Name: " + name + ", Department: " + department + ", GPA: " + gpa + ", CompletedCredits: " + completedCredits;
    }

    }
