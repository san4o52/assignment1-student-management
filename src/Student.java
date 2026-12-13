import java.util.Locale;

// A university student; all fields are private (encapsulation)
public class Student {

    // Lowest GPA a student can have
    public static final double MIN_GPA = 0.0;
    // Highest GPA a student can have (4.0 scale)
    public static final double MAX_GPA = 4.0;
    // GPA needed to be on the honors list
    public static final double HONORS_THRESHOLD = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    // Creates a new student with GPA 0.0 and 0 credits
    public Student(String name, String id, String major) {
        // Check that the values are not empty before saving them
        this.name = requireText(name, "Name");
        this.id = requireText(id, "ID");
        this.major = requireText(major, "Major");
        this.gpa = 0.0;
        this.credits = 0;
    }

    // Getters

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // Setters (with validation)

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    // Sets the GPA directly
    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA || Double.isNaN(gpa)) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", got: " + gpa);
        }
        this.gpa = gpa;
    }

    // Sets the total credits directly
    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative, got: " + credits);
        }
        this.credits = credits;
    }

    // Utility methods

    // Increases the total earned credits
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive, got: " + c);
        }
        this.credits += c;
    }

    // Updates the GPA
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    // Returns true if the student's GPA is 3.5 or higher
    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student[id=%s, name=%s, major=%s, gpa=%.2f, credits=%d%s]",
                id, name, major, gpa, credits, isHonors() ? ", HONORS" : "");
    }

    // Private helpers

    // Rejects null or blank strings and returns the trimmed value
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }
}
