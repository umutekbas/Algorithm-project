public class DropRecord {  // Öğrencinin bıraktığı dersle ilgili kayıtlarını tutat.
    private int studentId;
    private String courseCode;
    private long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {  // öğrencinin ID. ders kodu ve bırakma zamanını kayda aktarır.
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;

    }
    @Override  // Ders bırkma kaydını ekranda okunabilmesiiçin metne dönüştürür.
    public String toString() {
        return "studentId:" + studentId + ", courseCode:" + courseCode + ", dropTime: " + dropTime;
    }
    
}
