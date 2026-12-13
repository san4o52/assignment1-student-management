import java.util.Locale;

/**
 * Represents a course that a group of students is enrolled in.
 *
 * A Course "has" Students: it stores them in a private fixed-size array
 * (composition). Outside code cannot touch the array directly; it can only
 * add students through {@link #addStudent(Student, int)} and read results
 * through the calculation methods.
 */
public class Course {

    private String courseName;
    private String instructor;
    private final Student[] students;

    /**
     * Creates a course with room for a fixed number of students.
     *
     * @param courseName name of the course
     * @param instructor instructor's name
     * @param size       maximum number of students (must be positive)
     * @throws IllegalArgumentException if a name is blank or size is not positive
     */
    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got: " + size);
        }
        this.courseName = requireText(courseName, "Course name");
        this.instructor = requireText(instructor, "Instructor");
        this.students = new Student[size];
    }

    // ---------- Getters / setters ----------

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = requireText(courseName, "Course name");
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = requireText(instructor, "Instructor");
    }

    /** @return the maximum number of students the course can hold */
    public int getCapacity() {
        return students.length;
    }

    /** @return how many seats are currently filled */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the student at a given seat, or null if the seat is empty.
     *
     * @throws IndexOutOfBoundsException if index is outside the array
     */
    public Student getStudent(int index) {
        checkIndex(index);
        return students[index];
    }

    // ---------- Required methods ----------

    /**
     * Puts a student into the given seat of the array.
     *
     * @param s     the student to add (not null)
     * @param index seat position, 0 to capacity - 1
     * @throws IllegalArgumentException  if s is null
     * @throws IndexOutOfBoundsException if index is out of range
     * @throws IllegalStateException     if the seat is already taken
     */
    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Cannot add a null student");
        }
        checkIndex(index);
        if (students[index] != null) {
            throw new IllegalStateException("Seat " + index + " is already taken by "
                    + students[index].getName());
        }
        students[index] = s;
    }

    /**
     * Average GPA of all enrolled students. Empty seats are skipped.
     *
     * @return the average GPA, or 0.0 if nobody is enrolled
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * @return the enrolled student with the most credits, or null if the course is empty
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Course: %s | Instructor: %s | Enrolled: %d/%d | Avg GPA: %.2f%n",
                courseName, instructor, getEnrolledCount(), getCapacity(), courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append(String.format("  [%d] %s%n", i,
                    students[i] == null ? "(empty)" : students[i].toString()));
        }
        return sb.toString().trim();
    }

    // ---------- Private helpers ----------

    /** Rejects null or blank strings and returns the trimmed value. */
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range 0.." + (students.length - 1));
        }
    }
}
