public class DropRecord {
    private int studentId;
    private String courseCode;
    private long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;

    }
    @Override
    public String toString() {
        return "studentId:" + studentId + ", courseCode:" + courseCode + ", dropTime: " + dropTime;
    }
    
}
