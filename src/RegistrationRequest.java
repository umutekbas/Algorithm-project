public class RegistrationRequest {  // Bu sınıf, bir öğrencinin drs kaydını istiyor.
    private int studentId;
    private String courseCode;
    private long requestTime;
    
    public RegistrationRequest( int studentId, String courseCode, long requestTime) {  // Constructor, öğrencinin bilgilerini kaydeediyor. Bunlarda: ID, ders kodu  ve ders talep zamanı.
         this.studentId =studentId;
         this.courseCode =courseCode;
         this.requestTime = requestTime;
    }

    public int getStudentId() {  // Öğrencinin ID'sini döndürür.
        return studentId;
    }

    @Override  // "toString" in bilgileri ekranda okunabilicek bir metne dönüştüyor.
    public String toString() {
        return "studentId:" + studentId + ", courseCode:" + courseCode + ", requestTime: " + requestTime;
        
    }
    
}
