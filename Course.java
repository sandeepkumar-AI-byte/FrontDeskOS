 public class Course {

    private String courseCode;
    private String courseName;
    private String department;
    private String briefDetail;

    public Course(String courseCode, String courseName,
                  String department, String briefDetail) {
        this.courseCode  = courseCode;
        this.courseName  = courseName;
        this.department  = department;
        this.briefDetail = briefDetail;
    }

    public void displayCourse() {
        System.out.println("  [" + courseCode + "]  " + courseName);
        System.out.println("         " + briefDetail);
        System.out.println();
    }

    public String getCourseCode()  { return courseCode; }
    public String getCourseName()  { return courseName; }
    public String getDepartment()  { return department; }
    public String getBriefDetail() { return briefDetail; }
}
