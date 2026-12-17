package ASSIGNMENT_01;
import java.util.concurrent.ConcurrentHashMap;

public class RegisterCourseHashMap{

    public static void main(String[] args) {

    // 1. Create a ConcurrentHashMap
    ConcurrentHashMap<String, String> registrations =
            new ConcurrentHashMap<>();

    // 2. Add at least 50 student-course records
    for (int i = 1; i <= 50; i++) {

        String studentID = String.format("S%03d", i);
        String courseCode = "CS" + (100 + (i % 5) + 1);

        registrations.put(studentID, courseCode);
    }

    // 3. Retrieve the course registered by a specific student
    System.out.println("=== RETRIEVE STUDENT COURSE ===");

    String course = registrations.get("S001");

    System.out.println("S001 registered for: " + course);

    // 4. Update the course of a student
    System.out.println("\n=== UPDATE STUDENT COURSE ===");

    registrations.replace("S001", "CS200");

    System.out.println("S001 updated course: "
            + registrations.get("S001"));

    // 5. Check whether a student ID exists
    System.out.println("\n=== CHECK STUDENT ID ===");

    System.out.println("Does S010 exist? "
            + registrations.containsKey("S010"));

    // 6. Remove a student registration
    System.out.println("\n=== REMOVE REGISTRATION ===");

    registrations.remove("S050");

    System.out.println("S050 registration removed.");

    // 7. Display all registrations
    System.out.println("\n=== ALL REGISTRATIONS ===");

    registrations.forEach((studentID, courseCode) ->
            System.out.println(studentID + " : " + courseCode)
    );

    // Display total registrations
    System.out.println("\nTotal Registrations: "
            + registrations.size());
}
}