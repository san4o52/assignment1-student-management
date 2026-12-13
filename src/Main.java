import java.util.Locale;

/**
 * Driver program for the Student Management System.
 *
 * Part 1 shows how Student and Course objects work together.
 * Part 2 processes an array of students with static helper methods.
 * Part 3 shows that invalid data and bad indexes are rejected.
 */
public class Main {

    public static void main(String[] args) {
        // Always print decimals with a dot (3.80), whatever the system locale is
        Locale.setDefault(Locale.US);

        printHeader("PART 1: Creating and updating students");

        Student alice = new Student("Alice Johnson", "S001", "Computer Science");
        Student bob = new Student("Bob Smith", "S002", "Software Engineering");
        Student carol = new Student("Carol White", "S003", "Cybersecurity");
        Student dan = new Student("Dan Brown", "S004", "Data Science");
        Student eva = new Student("Eva Green", "S005", "Computer Science");

        System.out.println("Right after construction (gpa = 0.0, credits = 0):");
        System.out.println("  " + alice);

        // Modify GPAs and credits
        alice.updateGPA(3.8);
        alice.addCredits(60);

        bob.updateGPA(3.2);
        bob.addCredits(45);

        carol.updateGPA(3.95);
        carol.addCredits(30);
        carol.addCredits(12);

        dan.updateGPA(2.7);
        dan.addCredits(75);

        eva.updateGPA(3.5);
        eva.addCredits(50);

        System.out.println("\nAfter updating GPAs and credits:");
        Student[] students = {alice, bob, carol, dan, eva};
        for (Student s : students) {
            System.out.println("  " + s);
        }

        printHeader("PART 1: Course with composition");

        Course oop = new Course("Object-Oriented Programming", "Dr. Robert Miller", 6);
        for (int i = 0; i < students.length; i++) {
            oop.addStudent(students[i], i);
        }
        System.out.println(oop);

        Student topCredits = oop.highestCreditStudent();
        System.out.println("\nHighest-credit student: " + topCredits.getName()
                + " (" + topCredits.getCredits() + " credits)");
        System.out.printf("Course average GPA: %.2f%n", oop.courseAverageGPA());

        printHeader("PART 2: Student array processing");

        Student top = getTopStudent(students);
        System.out.printf("Highest GPA student: %s (GPA %.2f)%n", top.getName(), top.getGpa());
        System.out.println("Number of honors students (GPA >= 3.5): " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        printHeader("PART 3: Error handling");

        tryAction("Add student at index 10 (capacity 6)", () -> oop.addStudent(bob, 10));
        tryAction("Add student into a taken seat (index 0)", () -> oop.addStudent(bob, 0));
        tryAction("Add a null student", () -> oop.addStudent(null, 5));
        tryAction("Set GPA to 4.7", () -> alice.updateGPA(4.7));
        tryAction("Add -5 credits", () -> bob.addCredits(-5));
        tryAction("Create student with empty name", () -> new Student("  ", "S999", "Math"));
        tryAction("Create course with size 0", () -> new Course("Empty", "Nobody", 0));

        System.out.println("\nState is unchanged after the rejected operations:");
        System.out.println("  " + alice);
        System.out.println("  " + bob);
    }

    // ---------- Part 2: static array-processing methods ----------

    /**
     * Finds the student with the highest GPA.
     *
     * @param arr array of students (null entries are skipped)
     * @return the top student, or null if the array is null or empty
     */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Counts how many students are on the honors list.
     *
     * @param arr array of students (null entries are skipped)
     * @return number of students with GPA >= 3.5
     */
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Adds up the credits of every student.
     *
     * @param arr array of students (null entries are skipped)
     * @return sum of all credits
     */
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    // ---------- Output helpers ----------

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(" " + title);
        System.out.println("==================================================");
    }

    /** Runs an action that is expected to fail and prints the error message. */
    private static void tryAction(String description, Runnable action) {
        try {
            action.run();
            System.out.println("[NOT REJECTED] " + description);
        } catch (RuntimeException e) {
            System.out.println("[REJECTED] " + description);
            System.out.println("    -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
