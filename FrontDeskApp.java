import java.util.Scanner;
 
public class FrontDeskApp {
 
    private final Scanner            sc;
    private final VisitorManager     visitorManager;
    private final AppointmentManager appointmentManager;
    private final AdmissionManager   admissionManager;
    private final CourseManager      courseManager;
    private final Dashboard          dashboard;
 
    public FrontDeskApp() {
        this.sc                 = new Scanner(System.in);
        this.visitorManager     = new VisitorManager(sc);
        this.appointmentManager = new AppointmentManager(sc);
        this.admissionManager   = new AdmissionManager(sc);
        this.courseManager      = new CourseManager(sc);
        this.dashboard          = new Dashboard(visitorManager, appointmentManager, admissionManager);
    }
 
    public void run() {
        printBanner();
        boolean running = true;
 
        while (running) {
            printMainMenu();
            String choice = sc.nextLine().trim();
 
            switch (choice) {
 
          
                case "1": visitorManager.registerVisitor();          break;
                case "2": appointmentManager.bookAppointment();      break;
                case "3": admissionManager.visitorSide();             break;
                case "4": courseManager.recommendCourses();          break;
 
          
                case "5": visitorManager.viewAllVisitors();          break;
                case "6": visitorManager.updateVisitorStatus();      break;
                case "7": appointmentManager.addSlot();              break;
                case "8": appointmentManager.viewAllSlots();         break;
                case "9": appointmentManager.cancelAppointment();    break;
                case "10": admissionManager.staffSide();              break;
                case "11": dashboard.show();                         break;
                case "12": FileHandler.loadVisitors();               break;
                case "13":
                    FileHandler.generateReport(
                        visitorManager.getVisitors(),
                        appointmentManager.getSlots()
                    );
                    break;
 
                case "0":
                    System.out.println("\n  Thank you for using Front Desk OS. Goodbye.\n");
                    running = false;
                    break;
 
                default:
                    System.out.println("  Invalid option. Please try again.");
            }
        }
        sc.close();
    }
 
    
    private void printBanner() {
        System.out.println();
      
        System.out.println("                  FRONT DESK OS                 ");
        System.out.println("        University Front Desk Management        ");
   
    }
 
    private void printMainMenu() {
        System.out.println();
        
        System.out.println("     VISITOR SIDE                               ");
        
        System.out.println("    1.  Register as Visitor                     ");
        System.out.println("    2.  Book Faculty Appointment                ");
        System.out.println("    3.  Admission Test Registration             ");
        System.out.println("    4.  Course Recommendation                   ");
        System.out.println("  ");
        System.out.println("     UNIVERSITY / STAFF SIDE                    ");
        System.out.println("  ");
        System.out.println("    5.  View All Visitors                       ");
        System.out.println("    6.  Update Visitor Status                   ");
        System.out.println("    7.  Add Appointment Slot                    ");
        System.out.println("    8.  View All Appointment Slots              ");
        System.out.println("    9.  Cancel Appointment Slot                 ");
        System.out.println("    10. Admission Test Management               ");
        System.out.println("    11. Reception Dashboard                     ");
        System.out.println("    12. Load Stored Visitor Records             ");
        System.out.println("    13. Generate Report                         ");
        System.out.println("  ");
        System.out.println("    0.  Exit                                    ");
        System.out.print("  Select: ");
    }
}