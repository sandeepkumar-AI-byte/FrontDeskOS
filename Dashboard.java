import java.util.ArrayList;

public class Dashboard {

    private final VisitorManager     visitorManager;
    private final AppointmentManager appointmentManager;
    private final AdmissionManager   admissionManager;

    public Dashboard(VisitorManager vm, AppointmentManager am, AdmissionManager adm) {
        this.visitorManager     = vm;
        this.appointmentManager = am;
        this.admissionManager   = adm;
    }

    public void show() {
        ArrayList<Visitor>         visitors     = visitorManager.getVisitors();
        ArrayList<AppointmentSlot> slots        = appointmentManager.getSlots();

        long waiting = count(visitors, "Waiting");
        long inProg  = count(visitors, "In Progress");
        long served  = count(visitors, "Served");
        long booked  = slots.stream().filter(AppointmentSlot::isBooked).count();
        long avail   = slots.stream().filter(s -> !s.isBooked()).count();
        int  tests   = admissionManager.getAdmissionService().getTestRecords().size();

        System.out.println("\n  +==========================================+");
        System.out.println("  |          RECEPTION DASHBOARD             |");
        System.out.println("  +==========================================+");
        System.out.printf ("  |  Total Visitors Today : %-17d|%n", visitors.size());
        System.out.printf ("  |  Waiting              : %-17d|%n", waiting);
        System.out.printf ("  |  In Progress          : %-17d|%n", inProg);
        System.out.printf ("  |  Served               : %-17d|%n", served);
        System.out.println("  +==========================================+");
        System.out.printf ("  |  Appointment Slots    : %-17d|%n", slots.size());
        System.out.printf ("  |  Booked               : %-17d|%n", booked);
        System.out.printf ("  |  Available            : %-17d|%n", avail);
        System.out.println("  +==========================================+");
        System.out.printf ("  |  Admission Test Regs  : %-17d|%n", tests);
        System.out.println("  +==========================================+");

        showActiveQueue(visitors);
    }

    private void showActiveQueue(ArrayList<Visitor> visitors) {
        boolean hasActive = false;
        for (Visitor v : visitors) {
            if (!v.getStatus().equals("Served") && !v.getStatus().equals("Left")) {
                hasActive = true; break;
            }
        }
        if (!hasActive) { System.out.println("\n  Queue is currently empty."); return; }

        System.out.println("\n  --- Active Queue ---");
        System.out.println("  -----------------------------------------");
        for (Visitor v : visitors) {
            if (!v.getStatus().equals("Served") && !v.getStatus().equals("Left")) {
                System.out.printf("  %-12s | %-18s | %-22s | %s%n",
                        v.getToken(), v.getName(),
                        v.getDepartmentAssigned(), v.getStatus());
            }
        }
        System.out.println("  -----------------------------------------");
    }

    private long count(ArrayList<Visitor> list, String status) {
        return list.stream().filter(v -> v.getStatus().equalsIgnoreCase(status)).count();
    }
}
