import java.util.ArrayList;
import java.util.Scanner;

public class AppointmentManager {

    private final ArrayList<AppointmentSlot> slots;
    private final Scanner                    sc;

    public AppointmentManager(Scanner sc) {
        this.sc    = sc;
        this.slots = new ArrayList<>();
        loadDefaultSlots();
    }
// Unni already available slots
    private void loadDefaultSlots() {
        slots.add(new AppointmentSlot("Mudassir Ali",   "15-Jun-2026", "09:00 AM", "Room 101"));
        slots.add(new AppointmentSlot("Mudasir Ali",    "16-Jun-2026", "11:00 AM", "Room 101"));
        slots.add(new AppointmentSlot("Mansoor Ahmed",  "15-Jun-2026", "10:00 AM", "Room 205"));
        slots.add(new AppointmentSlot("Mansoor Ahmed",  "16-Jun-2026", "02:00 PM", "Room 205"));
        slots.add(new AppointmentSlot("Beenish Ahmed",  "15-Jun-2026", "09:00 AM", "Room 310"));
        slots.add(new AppointmentSlot("Beenish Ahmed",  "16-Jun-2026", "12:00 PM", "Room 310"));
    }

    // ── UNI SIDE: Add a new slot ──────────────────────────────────────────────
    public void addSlot() {
        System.out.println("\n  ===== ADD APPOINTMENT SLOT (UNI SIDE) =====");
        System.out.print("  Faculty Name : "); String faculty = sc.nextLine().trim();
        System.out.print("  Date         : "); String date    = sc.nextLine().trim();
        System.out.print("  Time         : "); String time    = sc.nextLine().trim();
        System.out.print("  Room         : "); String room    = sc.nextLine().trim();

        AppointmentSlot slot = new AppointmentSlot(faculty, date, time, room);
        slots.add(slot);
        System.out.println("  Slot added successfully. Slot ID: " + slot.getSlotId());
    }

    //uni view slots
    public void viewAllSlots() {
        System.out.println("\n  ===== ALL APPOINTMENT SLOTS =====");
        System.out.println("  -----------------------------------------");
        if (slots.isEmpty()) {
            System.out.println("  No slots defined yet.");
        } else {
            
        }
        System.out.println("  -----------------------------------------");
    }

    // ── VISITOR SIDE: Show available slots and let visitor pick ───────────────
    public void bookAppointment() {
        System.out.println("\n  ===== BOOK FACULTY APPOINTMENT =====");

        boolean anyAvailable = false;
        System.out.println("  Available Slots:");
        System.out.println("  -----------------------------------------");
        for (AppointmentSlot s : slots) {
            if (!s.isBooked()) {
                s.display(false);
                anyAvailable = true;
            }
        }
        System.out.println("  -----------------------------------------");

        if (!anyAvailable) {
            System.out.println("  No slots available at the moment. Please check back later.");
            return;
        }

        System.out.print("  Enter Slot ID to book: ");
        int slotId = readInt();
        System.out.print("  Your Name             : ");
        String visitorName = sc.nextLine().trim();

        for (AppointmentSlot s : slots) {
            if (s.getSlotId() == slotId) {
                if (s.book(visitorName)) {
                    FileHandler.saveAppointment(s);
                }
                return;
            }
        }
        System.out.println("  Invalid Slot ID.");
    }

    //Bookingcavcelling
    public void cancelAppointment() {
        System.out.print("  Enter Slot ID to cancel: ");
        int slotId = readInt();
        for (AppointmentSlot s : slots) {
            if (s.getSlotId() == slotId) {
                s.cancel();
                return;
            }
        }
        System.out.println("  Slot ID not found.");
    }

    private int readInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    public ArrayList<AppointmentSlot> getSlots() { return slots; }
}
