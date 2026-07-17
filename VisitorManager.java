import java.util.ArrayList;
import java.util.Scanner;

public class VisitorManager {

    private final ArrayList<Visitor> visitors;
    private final Scanner            sc;

    public VisitorManager(Scanner sc) {
        this.sc       = sc;
        this.visitors = new ArrayList<>();
    }

    public void registerVisitor() {
        System.out.println("\n  ===== VISITOR REGISTRATION =====");
        System.out.print("  Full Name   : ");
        String name    = sc.nextLine().trim();

        System.out.print("  CNIC / ID   : ");
        String id      = sc.nextLine().trim();

        System.out.print("  Phone       : ");
        String phone   = sc.nextLine().trim();

        System.out.print("  Email       : ");
        String email   = sc.nextLine().trim();

        System.out.println(); 
        System.out.println("  Purpose of Visit:");
        System.out.println("    1. Admission");
        System.out.println("    2. Scholarship");
        System.out.println("    3. Faculty Meeting");
        System.out.println("    4. Finance");
        System.out.println("    5. Library");
        System.out.println("    6. Hostel");
        System.out.println("    7. Exam");
        System.out.println("    8. Result");
        System.out.println("    9. Transport");
        System.out.println("   10. Other");
        System.out.print("  Select purpose (1-10): ");
 
        String purposeChoice = sc.nextLine().trim();
        String purpose = getPurposeFromChoice(purposeChoice);

        

        Visitor v = new Visitor(name, id, phone, email, purpose);
        visitors.add(v);

        System.out.println();
        v.displayInfo();

        System.out.println("  >> Visitor automatically directed to: " + v.getDepartmentAssigned());
        v.sendReminder();
        FileHandler.saveVisitor(v);
    }

    private String getPurposeFromChoice(String choice) {
        switch (choice) {
            case "1":  return "admission";
            case "2":  return "scholarship";
            case "3":  return "faculty meeting";
            case "4":  return "finance";
            case "5":  return "library";
            case "6":  return "hostel";
            ca 5se "7":  return "exam";
            case "8":  return "result";
            case "9":  return "transport";
            default:   return "general";
        }
    }

   //view visitorsa
    public void viewAllVisitors() {
        if (visitors.isEmpty()) {
            System.out.println("\n  No visitors registered yet.");
            return;
        }
        System.out.println("\n  ===== ALL VISITORS (" + visitors.size() + ") =====");
        for (Visitor v : visitors) {
            v.displayInfo();
        }
    }

    // ── Update visitor status ─────────────────────────────────────────────────
    public void updateVisitorStatus() {
        if (visitors.isEmpty()) {
            System.out.println("\n  No visitors to update.");
            return;
        }
        System.out.print("  Enter token (e.g. ADM-101): ");
        String token = sc.nextLine().trim();

        Visitor found = findByToken(token);
        if (found == null) {
            System.out.println("  Token not found.");
            return;
        }
        System.out.println("  Status options:");
        System.out.println("    1. Waiting");
        System.out.println("    2. In Progress");
        System.out.println("    3. Served");
        System.out.println("    4. Left");
        System.out.print("  Select status (1-4): ");
        String s = sc.nextLine().trim();
        String[] statuses = {"Waiting", "In Progress", "Served", "Left"};
        int idx = Integer.parseInt(s) - 1;
        if (idx >= 0 && idx < statuses.length) {
            found.updateStatus(statuses[idx]);
        } else {
            System.out.println("  Invalid selection.");
        }
    }

    // ── Find visitor by token ─────────────────────────────────────────────────
    public Visitor findByToken(String token) {
        for (Visitor v : visitors) {
            if (v.getToken().equalsIgnoreCase(token)) return v;
        }
        return null;
    }

    public ArrayList<Visitor> getVisitors() { return visitors; }
}
