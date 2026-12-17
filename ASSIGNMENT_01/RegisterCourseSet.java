package ASSIGNMENT_01;
//CONCURRENT SET
import java.util.Set;
import java.util.concurrent.*;

public class RegisterCourseSet {

    public static void main(String[] args) {

        //Create a Set
        Set<String> courses = ConcurrentHashMap.newKeySet();

        //add Courses
        courses.add("CS101");
        courses.add("CS102");
        courses.add("CS103");
        courses.add("CS104");
        courses.add("CS105");

        // 3. Attempt to add duplicate course codes
        System.out.println("=== ADD DUPLICATE COURSES ===");
        System.out.println("Add CS101 again: "
                + courses.add("CS101"));

        System.out.println("Add CS102 again: "
                + courses.add("CS102"));


        // 4. Display all unique course codes
        System.out.println("\n=== UNIQUE COURSE CODES ===");

        courses.forEach(course ->
                System.out.println(course)
        );

        // 5. Check whether a course code exists
        System.out.println("\n=== CHECK COURSE ===");

        System.out.println("CS103 exists? " +
        courses.contains("CS103") );

        // 6. Remove one course code
        System.out.println("\n=== REMOVE COURSE ===");

        courses.remove("CS104");

        System.out.println("CS104 has been removed.");

        // 7. Display remaining course codes
        System.out.println("\n=== REMAINING COURSES ===");

        courses.forEach(System.out::println);

        // 8. Display total number of unique courses
        System.out.println("\nTotal Unique Courses: "
                + courses.size());
    }
}
