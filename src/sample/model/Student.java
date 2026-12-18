package sample.model;

public class Student {
    private final String id;
    private final String name;
    private final String department;
    private final int level;
    private final double gpa;

    public Student(String id, String name, String department, int level, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.level = level;
        this.gpa = gpa;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getLevel() { return level; }
    public double getGpa() { return gpa; }
    public String getStatus() { return gpa >= 2.0 ? "Active" : "At Risk"; }
}
