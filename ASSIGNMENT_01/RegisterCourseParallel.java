
package ASSIGNMENT_01;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RegisterCourseParallel {

    public static void main(String[] args) {

        // 1. Create a ConcurrentHashMap
        ConcurrentHashMap<String, String> registrations =
                new ConcurrentHashMap<>();

        // 2. Add 50 student-course records
        for (int i = 1; i <= 50; i++) {

            String studentID = String.format("S%03d", i);
            String courseCode = "CS" + (100 + (i % 5) + 1);

            registrations.put(studentID, courseCode);
        }

        // 3. Count registrations for each course
        System.out.println("=== COURSE REGISTRATION ANALYSIS ===");

        Map<String, Long> totals =
                registrations.values()
                        .parallelStream()
                        .collect(Collectors.groupingByConcurrent(
                                course -> course,
                                Collectors.counting()
                        ));

        // 4. Display registration count for each course
        totals.forEach((course, count) ->
                System.out.println(course + " : " + count)
        );

        // 5. Identify the most popular course
        System.out.println("\n=== MOST POPULAR COURSE ===");

        totals.entrySet()
                .stream()
                .max(Map.Entry.<String, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .ifPresent(entry ->
                        System.out.println(
                                entry.getKey() + " : "
                                        + entry.getValue()
                                        + " registrations"
                        )
                );

        // 6. Display thread names used during processing
        System.out.println("\n=== THREAD PROCESSING ===");

        registrations.entrySet()
                .parallelStream()
                .forEach(entry ->
                        System.out.println(
                                Thread.currentThread().getName()
                                        + " processing "
                                        + entry.getKey()
                                        + " - "
                                        + entry.getValue()
                        )
                );

        // 7. Display total registrations
        System.out.println("\nTotal Registrations: "
                + registrations.size());
    }
}
