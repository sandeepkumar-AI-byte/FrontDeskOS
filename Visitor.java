public class Visitor extends Person implements Notifiable {

    private String purposeOfVisit;
    private String departmentAssigned;
    private String token;
    private String status;

    private static int tokenCounter = 100;

    public Visitor(String name, String id, String phone, String email,
                   String purposeOfVisit) {
        super(name, id, phone, email);
        this.purposeOfVisit   = purposeOfVisit;
        this.status           = "Waiting";
        this.departmentAssigned = assignDepartment(purposeOfVisit);
        this.token            = generateToken();
    }

    // ── Smart Department Routing ──────────────────────────────────────────────
    //  Called automatically on registration — visitor does not choose department
    // ─────────────────────────────────────────────────────────────────────────
    private String assignDepartment(String purpose) {
        switch (purpose.toLowerCase()) {
            case "admission":        return "Admission Office";
            case "scholarship":      return "Scholarship Office";
            case "faculty meeting":  return "Faculty Block";
            case "finance":          return "Finance Department";
            case "library":          return "Library";
            case "hostel":           return "Hostel Office";
            case "exam":             return "Examination Department";
            case "result":           return "Examination Department";
            case "transport":        return "Transport Office";
            default:                 return "General Reception";
        }
    }

    // ── Token Generation ──────────────────────────────────────────────────────
    private String generateToken() {
        tokenCounter++;
        String prefix;
        switch (purposeOfVisit.toLowerCase()) {
            case "admission":       prefix = "ADM"; break;
            case "scholarship":     prefix = "SCH"; break;
            case "faculty meeting": prefix = "FAC"; break;
            case "finance":         prefix = "FIN"; break;
            case "exam":
            case "result":          prefix = "EXM"; break;
            default:                prefix = "GEN"; break;
        }
    return prefix + "-" + tokenCounter;

    }

    // ── Status Update ─────────────────────────────────────────────────────────
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Status updated for " + getName() + " -> " + newStatus);
    }

    // ── Notifiable Interface ──────────────────────────────────────────────────
    @Override
    public void sendNotification(String message) {
        System.out.println("[NOTIFICATION to " + getName() + "]: " + message);
    }

    @Override
    public void sendReminder() {
        System.out.println("[REMINDER]: " + getName() + ", your token is " + token
                + ". Please proceed to: " + departmentAssigned);
    }

    // ── Display ───────────────────────────────────────────────────────────────
    @Override
    public void displayInfo() {
        System.out.println("  -----------------------------------------");
        System.out.println("  VISITOR RECORD");
        System.out.println("  -----------------------------------------");
        System.out.println("  Name        : " + getName());
        System.out.println("  ID          : " + getId());
        System.out.println("  Phone       : " + getPhone());
        System.out.println("  Purpose     : " + purposeOfVisit);
        System.out.println("  Directed to : " + departmentAssigned);
        System.out.println("  Token       : " + token);
        System.out.println("  Status      : " + status);
        System.out.println("  -----------------------------------------");
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getPurposeOfVisit()     { return purposeOfVisit; }
    public String getDepartmentAssigned() { return departmentAssigned; }
    public String getToken()              { return token; }
    public String getStatus()             { return status; }
}
