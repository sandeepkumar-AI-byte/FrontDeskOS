public class AdmissionTestSlot {

    private int    slotId;
    private String program;
    private String testDate;
    private String testCenter;
    private int    totalSeats;
    private int    bookedSeats;

    private static int counter = 0;

    public AdmissionTestSlot(String program, String testDate,
                              String testCenter, int totalSeats) {
        counter++;
        this.slotId      = counter;
        this.program     = program;
        this.testDate    = testDate;
        this.testCenter  = testCenter;
        this.totalSeats  = totalSeats;
        this.bookedSeats = 0;
    }

    // ── Reserve a seat ────────────────────────────────────────────────────────
    public boolean reserveSeat() {
        if (bookedSeats >= totalSeats) {
            System.out.println("No seats available in this slot.");
            return false;
        }
        bookedSeats++;
        return true;
    }

    // ── Display ───────────────────────────────────────────────────────────────
    public void display() {
        int remaining = totalSeats - bookedSeats;
        System.out.println("  Slot " + slotId + " | " + program
                + " | Date: " + testDate
                + " | Center: " + testCenter
                + " | Seats left: " + remaining + "/" + totalSeats);
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getSlotId()     { return slotId; }
    public String getProgram()    { return program; }
    public String getTestDate()   { return testDate; }
    public String getTestCenter() { return testCenter; }
    public int    getTotalSeats() { return totalSeats; }
    public int    getBookedSeats(){ return bookedSeats; }
    public boolean isFull()       { return bookedSeats >= totalSeats; }
}
