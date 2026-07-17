// ─────────────────────────────────────────────────────────────
//  Person — Abstract base class
//  Common attributes shared by all people in the system
// ─────────────────────────────────────────────────────────────
public abstract class Person {

    private String name;
    private String id;
    private String phone;
    private String email;

    public Person(String name, String id, String phone, String email) {
        this.name  = name;
        this.id    = id;
        this.phone = phone;
        this.email = email;
    }

    public abstract void displayInfo();

    
    public String getName()  { return name; }
    public String getId()    { return id; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    
    public void setName(String name)   { this.name = name; }
    public void setId(String id)       { this.id = id; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
}
