public class AdmissionTest {

    private String rollNumber;
    private String applicantName;
    private String program;
    private String testDate;
    private String testCenter;
    private String status;

    private static int Counter = 1000;

    public AdmissionTest(String applicantName, AdmissionTestSlot slot) {
        Counter++;
        this.rollNumber    = "ROLL-" + Counter;
        this.applicantName = applicantName;
        this.program       = slot.getProgram();
        this.testDate      = slot.getTestDate();
        this.testCenter    = slot.getTestCenter();
        this.status        = "Registered";
    }

    public void markAppeared() {
        this.status = "Appeared";
        System.out.println(applicantName + " marked as appeared.");
    }

    public void displayTestInfo() {
        System.out.println("  -----------------------------------------");
        System.out.println("  ADMISSION TEST RECORD");
        System.out.println("  Roll No   : " + rollNumber);
        System.out.println("  Applicant : " + applicantName);
        System.out.println("  Program   : " + program);
        System.out.println("  Test Date : " + testDate);
        System.out.println("  Center    : " + testCenter);
        System.out.println("  Status    : " + status);
        System.out.println("  -----------------------------------------");
    }

    public String getRollNumber()    { return rollNumber; }
    public String getApplicantName() { return applicantName; }
    public String getProgram()       { return program; }
    public String getTestDate()      { return testDate; }
    public String getStatus()        { return status; }
}
