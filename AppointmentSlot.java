public class AppointmentSlot {

    private int    slotId;
    private String facultyName;
    private String date;
    private String time;
    private String room;
    private boolean booked;
    private String bookedByName;   // visitor name once booked

    private static int counter = 0;

    public AppointmentSlot(String facultyName, String date, String time, String room) {
        counter++;
        this.slotId      = counter;
        this.facultyName = facultyName;
        this.date        = date;
        this.time        = time;
        this.room        = room;
        this.booked      = false;
        this.bookedByName = "-";
    }

    // ── Book this slot ────────────────────────────────────────────────────────
    public boolean book(String visitorName) {
        if (booked) {
            System.out.println("This slot is already booked.");
            return false;
        }
        this.booked       = true;
        this.bookedByName = visitorName;
        System.out.println("Slot confirmed for " + visitorName
                + " with " + facultyName + " on " + date + " at " + time);
        return true;
    }

    // ── Cancel booking ────────────────────────────────────────────────────────
    public void cancel() {
        this.booked       = false;
        this.bookedByName = "-";
        System.out.println("Slot " + slotId + " has been cancelled and is now available.");
    }

    // ── Display ───────────────────────────────────────────────────────────────
    public void display(boolean showStatus) {
        String status = booked ? "[BOOKED by " + bookedByName + "]" : "[AVAILABLE]";
        System.out.println("  Slot " + slotId + " | " + facultyName
                + " | " + date + " | " + time
                + " | Room: " + room
                + (showStatus ? " | " + status : ""));
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getSlotId()      { return slotId; }
    public String getFacultyName() { return facultyName; }
    public String getDate()        { return date; }
    public String getTime()        { return time; }
    public String getRoom()        { return room; }
    public boolean isBooked()      { return booked; }
    public String getBookedByName(){ return bookedByName; }
}
