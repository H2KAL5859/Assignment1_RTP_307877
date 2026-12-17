package ASSIGNMENT_01;
import java.util.concurrent.ConcurrentLinkedQueue;
public class RegisterCourseQueue {

    public static void main(String[] args) {

        ConcurrentLinkedQueue<String> requests = new ConcurrentLinkedQueue<>();


        // 2. Add registration requests into the queue
        requests.add("S001 - Register CS101");
        requests.offer("S002 - Register CS102");
        requests.offer("S003 - Register CS103");
        requests.offer("S004 - Register CS104");
        requests.offer("S005 - Register CS105");

        // 3. Display all registration requests
        System.out.println("=== REGISTRATION REQUESTS ===");

        requests.forEach(request ->
                System.out.println(request)
        );

        // 4. Display the first request waiting to be processed
        System.out.println("\n=== FIRST REQUEST ===");

        System.out.println("Next Request: " + requests.peek());

        // 5. Process and remove requests one by one
        System.out.println("\n=== PROCESSING REQUESTS ===");

        while (!requests.isEmpty()) {

            String request = requests.poll();

            System.out.println("Processing: " + request);
        }

        // 6. Check whether the queue is empty
        System.out.println("\n=== QUEUE STATUS ===");

        System.out.println("Is queue empty? "
                + requests.isEmpty());
    }
}

