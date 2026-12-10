public class RegistrationRequest {
    private int studentId;
    private String courseCode;
    private long requestTime;
    
    public RegistrationRequest( int studentId, String courseCode, long requestTime) {
         this.studentId =studentId;
         this.courseCode =courseCode;
         this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return "studentId:" + studentId + ", courseCode:" + courseCode + ", requestTime: " + requestTime;
        
    }
    
}
