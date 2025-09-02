package iuh.fit.se;

/**
 * @description: Class Course represents a course in school
 * @author: 
 * @version: 1.0
 * @created: 01-Sep-2025
 */
public class Course {
    private final String id;
    private final String title;
    private final int credit;
    private final String department;

    public Course(String id, String title, int credit, String department) {
        if (id == null || id.length() < 3 || !id.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("ID must have at least 3 characters and contain only letters or digits");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        if (credit <= 0) {
            throw new IllegalArgumentException("Credit must be greater than 0");
        }
        this.id = id;
        this.title = title.trim();
        this.credit = credit;
        this.department = (department == null) ? "" : department.trim();
    }

    public String getId()        { return id; }
    public String getTitle()     { return title; }
    public int    getCredit()    { return credit; }
    public String getDepartment(){ return department; }

    @Override
    public String toString() {
        return String.format("%-10s %-28s %-6d %-18s", id, title, credit, department);
    }
}
