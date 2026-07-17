import java.util.ArrayList;
import java.util.Scanner;

public class CourseManager {

    private final ArrayList<Course> courses;
    private final Scanner           sc;

    public CourseManager(Scanner sc) {
        this.sc      = sc;
        this.courses = new ArrayList<>();
        loadCatalog();
    }

    // ── Course Catalog ────────────────────────────────────────────────────────
    private void loadCatalog() {
        // Computer Science
        courses.add(new Course("CS101", "Introduction to Programming",
                "Computer Science",
                "Fundamentals of programming logic, variables, loops and functions."));
        courses.add(new Course("CS201", "Data Structures",
                "Computer Science",
                "Arrays, linked lists, stacks, queues, trees and their applications."));
        courses.add(new Course("CS301", "Object Oriented Programming",
                "Computer Science",
                "Classes, objects, inheritance, polymorphism and encapsulation in Java."));
        courses.add(new Course("CS401", "Database Systems",
                "Computer Science",
                "Relational databases, SQL queries, ER diagrams and normalization."));

        // Artificial Intelligence
        courses.add(new Course("EE101", "Circuit Analysis",
                "Artificial Intelligence",
                "Basic circuit elements, Ohms law, Kirchhoffs laws and network theorems."));
        courses.add(new Course("EE201", "Digital Logic Design",
                "Artificial Intelligence",
                "Logic gates, Boolean algebra, combinational and sequential circuits."));

        // Business Administration
        courses.add(new Course("BBA101", "Principles of Management",
                "Business Administration",
                "Management functions, organizational structure and business strategy."));
        courses.add(new Course("BBA201", "Financial Accounting",
                "Business Administration",
                "Accounting cycle, financial statements, ledgers and balance sheets."));

        // Fashion Designing
        courses.add(new Course("ME101", "Engineering Drawing",
                "Fashion Designing",
                "Technical drawing standards, orthographic projections and CAD basics."));
        courses.add(new Course("ME201", "Thermodynamics",
                "Fashion Designing",
                "Laws of Fashion, trend and creativity."));
    }

    // ── Course Recommendation ─────────────────────────────────────────────────
    public void recommendCourses() {
        System.out.println("\n  ===== COURSE RECOMMENDATION =====");
        System.out.println("  Departments:");
        System.out.println("    1. Computer Science");
        System.out.println("    2. Artificial Intelligence");
        System.out.println("    3. Business Administration");
        System.out.println("    4. Fashion Designing");
        System.out.println("    5. Show All Courses");
        System.out.print("  Select (1-5): ");

        String choice = sc.nextLine().trim();
        String keyword;

        switch (choice) {
            case "1": keyword = "computer science";        break;
            case "2": keyword = "artificial intelligence";  break;
            case "3": keyword = "business administration"; break;
            case "4": keyword = "fashion designing";       break;
            default:  keyword = "";                        break;
        }

        System.out.println();
        boolean found = false;
        for (Course c : courses) {
            if (keyword.isEmpty() || c.getDepartment().toLowerCase().contains(keyword)) {
                c.displayCourse();
                found = true;
            }
        }
        if (!found) System.out.println("  No courses found.");
    }
}
