import java.util.Scanner;

public class AdmissionManager {

    private final AdmissionService admService;
    private final Scanner          sc;

    public AdmissionManager(Scanner sc) {
        this.sc         = sc;
        this.admService = new AdmissionService();
    }

    public void visitorSide() {
        System.out.println("   ADMISSION TEST REGISTRATION    ");
        admService.displayAvailableSlots();

        System.out.print("  Enter Slot ID to register: ");
        int slotId;
        try { slotId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("  Invalid input.");
         return; }

        System.out.print("  Your Full Name: ");
        String name = sc.nextLine().trim();

        admService.registerStudent(name, slotId);
    }

    public void staffSide() {
        System.out.println("\n  ===== ADMISSION TEST MANAGEMENT =====");
        System.out.println("  1. Add New Test Slot");
        System.out.println("  2. View All Test Slots");
        System.out.println("  3. View All Student Registrations");
        System.out.print("  Select: ");

        switch (sc.nextLine().trim()) {
            case "1": addSlot();                                break;
            case "2": admService.displayAllSlots();            break;
            case "3": admService.displayAllRegistrations();    break;
            default:  System.out.println("  Invalid option.");
        }
    }

    private void addSlot() {
        System.out.println("  ===== ADD NEW TEST SLOT =====");
        System.out.print("  Program     : "); String program = sc.nextLine().trim();
        System.out.print("  Test Date   : "); String date    = sc.nextLine().trim();
        System.out.print("  Test Center : "); String center  = sc.nextLine().trim();
        System.out.print("  Total Seats : ");
        int seats;
        try { seats = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { seats = 30; }

        admService.addSlot(program, date, center, seats);
    }

    public AdmissionService getAdmissionService() {
         return admService; 
        }
}