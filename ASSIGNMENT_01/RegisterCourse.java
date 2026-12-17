package ASSIGNMENT_01;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class RegisterCourse {
        public static void main(String[] args) {

            // 1. Create CopyOnWriteArrayList
            CopyOnWriteArrayList<String> registrations =
                    new CopyOnWriteArrayList<>();

            // 2. Add 50 registration records
            for (int i = 1; i <= 50; i++) {

                registrations.add(
                        "REG" + i + " - Student" + i
                                + " - CS" + (101 + (i % 5))
                );
            }

            // 3. Display all registration records using lambda
            System.out.println("=== ALL REGISTRATION RECORDS ===");

            registrations.forEach(record ->
                    System.out.println(record)
            );

            // 4. Display total registration requests
            System.out.println("\nTotal Registration Requests: "
                    + registrations.size());

            // 5. Check whether a specific course registration exists
            String searchRecord = "REG10 - Student10 - CS101";

            System.out.println("\n=== SEARCH REGISTRATION ===");

            System.out.println(
                    registrations.contains(searchRecord)
                            ? "Course registration found: " + searchRecord
                            : "Course registration not found."
            );

            // 6. Retrieve registration at index 10
            System.out.println("\n=== REGISTRATION AT INDEX 10 ===");

            System.out.println(registrations.get(10));

        }
    }