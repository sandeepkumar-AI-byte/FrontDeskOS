import java.util.ArrayList;

public class AdmissionService extends Service {

    private ArrayList<AdmissionTestSlot> availableSlots;
    private ArrayList<AdmissionTest>     registrations;

    public AdmissionService() {
        super("Admission Service", "SVC-ADM");
        this.availableSlots = new ArrayList<>();
        this.registrations  = new ArrayList<>();
        loadDefaultSlots();
    }

    private void loadDefaultSlots() {
        availableSlots.add(new AdmissionTestSlot("BS Computer Science", "15-Aug-2025", "Main Campus Hall A", 50));
        availableSlots.add(new AdmissionTestSlot("BS Artificial Intelligence",   "16-Aug-2025", "Main Campus Hall B", 40));
        availableSlots.add(new AdmissionTestSlot("BBA",                 "17-Aug-2025", "Commerce Block",     60));
        availableSlots.add(new AdmissionTestSlot("BS Fashion Designing",   "18-Aug-2025", "Eng Block Hall",     35));
    }

   
    public void addTestSlot(String program, String date, String center, int seats) {
        AdmissionTestSlot slot = new AdmissionTestSlot(program, date, center, seats);
        availableSlots.add(slot);
        System.out.println("Test slot added: " + program + " on " + date);
    }

    public void displayAvailableSlots() {
        System.out.println("  Available Admission Test Slots:");
        System.out.println("  -----------------------------------------");
        boolean any = false;
        for (AdmissionTestSlot s : availableSlots) {
            if (!s.isFull()) { s.display(); any = true; }
        }
        if (!any) System.out.println("  No slots available at the moment.");
        System.out.println("  -----------------------------------------");
    }

    // ── Student Side: Register in a slot ─────────────────────────────────────
    public void registerStudent(String applicantName, int slotId) {
        for (AdmissionTestSlot slot : availableSlots) {
            if (slot.getSlotId() == slotId) {
                if (slot.reserveSeat()) {
                    AdmissionTest test = new AdmissionTest(applicantName, slot);
                    registrations.add(test);
                    test.displayTestInfo();
                    FileHandler.saveAdmissionTest(test);
                }
                return;
            }
        }
        System.out.println("Invalid slot ID.");
    }

    // ── Uni Side: View all registrations ─────────────────────────────────────
    public void displayAllRegistrations() {
        if (registrations.isEmpty()) {
            System.out.println("No registrations yet.");
            return;
        }
        System.out.println("\n  All Admission Test Registrations:");
        for (AdmissionTest t : registrations) {
            t.displayTestInfo();
        }
    }

    // ── Polymorphism: override processRequest ─────────────────────────────────
    @Override
    public void processRequest(Visitor visitor) {
        System.out.println("[Admission Service] Processing request for: " + visitor.getName());
        visitor.updateStatus("In Progress - Admission");
        visitor.sendNotification("Your admission inquiry is being handled. Directed to: "
                + visitor.getDepartmentAssigned());
    }

    public ArrayList<AdmissionTest> getTestRecords() { return registrations; }
}
