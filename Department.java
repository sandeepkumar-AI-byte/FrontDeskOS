
public class Department {

    private String name;
    private String location;
    private String headName;

    public Department(String name, String location, String headName) {
        this.name     = name;
        this.location = location;
        this.headName = headName;
    }

    public void displayInfo() {
        System.out.println("  Dept: " + name
                + " | Location: " + location
                + " | Head: " + headName);
    }

    public String getName()     { return name; }
    public String getLocation() { return location; }
    public String getHeadName() { return headName; }

    public void setName(String name)         { this.name = name; }
    public void setLocation(String location) { this.location = location; }
    public void setHeadName(String h)        { this.headName = h; }
}
