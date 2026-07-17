import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String VISITORS_FILE     = "visitors.txt";
    private static final String APPOINTMENTS_FILE = "appointments.txt";
    private static final String TESTS_FILE        = "admission_tests.txt";

    //visitor_file saving
    public static void saveVisitor(Visitor v) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(VISITORS_FILE, true))) {
            pw.println(v.getName() + "," + v.getId() + "," + v.getPhone()
                    + "," + v.getPurposeOfVisit() + "," + v.getDepartmentAssigned()
                    + "," + v.getStatus());
            System.out.println("[FILE] Visitor record saved.");
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Could not save visitor: " + e.getMessage());
        }
    }

 
    public static void saveAppointment(AppointmentSlot slot) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(APPOINTMENTS_FILE, true))) {
            pw.println(slot.getSlotId() + "," + slot.getFacultyName()
                    + "," + slot.getDate() + "," + slot.getTime()
                    + "," + slot.getRoom() + "," + slot.getBookedByName());
            System.out.println("[FILE] Appointment record saved.");
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Could not save appointment: " + e.getMessage());
        }
    }

  
    public static void saveAdmissionTest(AdmissionTest t) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TESTS_FILE, true))) {
            pw.println(t.getRollNumber() + "," + t.getApplicantName()
                    + "," + t.getProgram() + "," + t.getTestDate()
                    + "," + t.getStatus());
            System.out.println("[FILE] Admission test record saved.");
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Could not save test: " + e.getMessage());
        }
    }


    public static void loadVisitors() {
        File file = new File(VISITORS_FILE);
        if (!file.exists()) {
            System.out.println("[FILE] No visitor records found on disk.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\n  Stored Visitor Records:");
            System.out.println("  -----------------------------------------");
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length >= 8) {
                    System.out.println("  " + p[5 ] + " | " + p[0]
                            + " | Dept: " + p[4]
                            + " | Status: " + p[7]);
                }
            }
            System.out.println("  -----------------------------------------");
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Could not read visitors: " + e.getMessage());
        }
    }

    //gen full report
    public static void generateReport(ArrayList<Visitor> visitors,
                                      ArrayList<AppointmentSlot> appointments) {
        String reportFile = "report.txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(reportFile))) {
            pw.println("====== FRONT DESK OS - REPORT ======");
            pw.println("Total Visitors    : " + visitors.size());
            pw.println("Total Appointments: " + appointments.size());
            pw.println();
            pw.println("--- VISITOR DETAILS ---");
            for (Visitor v : visitors) {
                pw.println(v.getToken() + " | " + v.getName()
                        + " | " + v.getDepartmentAssigned()
                        + " | " + v.getStatus());
            }
            pw.println();
            pw.println("--- APPOINTMENT DETAILS ---");
            for (AppointmentSlot s : appointments) {
                pw.println("Slot " + s.getSlotId() + " | " + s.getFacultyName()
                        + " | " + s.getDate() + " " + s.getTime()
                        + " | Booked by: " + s.getBookedByName());
            }
            System.out.println("[FILE] Report saved to " + reportFile);
        } catch (IOException e) {
            System.out.println("[FILE ERROR] Report generation failed: " + e.getMessage());
        }
    }
}
