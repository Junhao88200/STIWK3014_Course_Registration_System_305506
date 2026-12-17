import java.util.*;
import java.util.concurrent.*;

public class Course_Registration_System {
    private static final String[] COURSES = {
            "STIWK3014", "STIWK3024", "STIDK3013", "STIWK2044", "STIWK2114"
    };

    public static void main(String[] args) {
        task1();
        task2();
        ConcurrentHashMap<String, String> registrations = task3();
        task4();
        task5(registrations);
    }

    // Task 1: Concurrent List
    static void task1() {
        System.out.println("\n=== TASK 1: CONCURRENT LIST ===");
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        for (int i = 0; i < 50; i++) {
            list.add(COURSES[i % COURSES.length]);
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Request " + (i + 1) + ": " + list.get(i));
        }
        System.out.println("Total requests: " + list.size());
        System.out.println("Contains STIWK3014: " + list.contains("STIWK3014"));
        System.out.println("Record at index 10: " + list.get(10));
    }

    // Task 2: Concurrent Set
    static void task2() {
        System.out.println("\n=== TASK 2: CONCURRENT SET ===");
        Set<String> courses = ConcurrentHashMap.newKeySet();
        for (String course : COURSES) {
            courses.add(course);
        }
        System.out.println("Duplicate added: " + courses.add("STIWK3014"));
        System.out.println("Unique courses: " + new TreeSet<>(courses));
        System.out.println("Total unique courses: " + courses.size());
        System.out.println("Contains STIWK3024: " + courses.contains("STIWK3024"));
        System.out.println("Removed STIWK3024: " + courses.remove("STIWK3024"));
        System.out.println("Remaining courses: " + new TreeSet<>(courses));
        System.out.println("Remaining total: " + courses.size());
    }

    // Task 3: Concurrent Map
    static ConcurrentHashMap<String, String> task3() {
        System.out.println("\n=== TASK 3: CONCURRENT MAP ===");
        ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
        for (int i = 0; i < 50; i++) {
            map.put("S" + (1001 + i), COURSES[i % COURSES.length]);
        }
        System.out.println("Initial registrations: " + map.size());
        System.out.println("S1001 course: " + map.get("S1001"));
        map.replace("S1002", "STIWK3014");
        System.out.println("Updated S1002: " + map.get("S1002"));
        System.out.println("S1003 exists: " + map.containsKey("S1003"));
        System.out.println("Removed S1005: " + map.remove("S1005"));
        System.out.println("Remaining registrations: " + map.size());
        new TreeMap<>(map).forEach((id, course) -> System.out.println(id + " -> " + course));
        return map;
    }

    // Task 4: Concurrent Queue
    static void task4() {
        System.out.println("\n=== TASK 4: CONCURRENT QUEUE ===");
        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
        queue.offer("S1001 - ADD STIWK3014");
        queue.offer("S1002 - DROP STIWK3024");
        queue.offer("S1003 - UPDATE STIDK3013");
        queue.offer("S1004 - ADD STIWK2044");
        queue.offer("S1005 - ADD STIWK2114");
        System.out.println("First waiting request: " + queue.peek());
        while (!queue.isEmpty()) {
            String request = queue.poll();
            if (request != null) {
                System.out.println("Processing: " + request);
            }
        }
        System.out.println("Queue empty: " + queue.isEmpty());
    }

    // Task 5: Parallel Stream Analysis
    static void task5(ConcurrentHashMap<String, String> map) {
        System.out.println("\n=== TASK 5: PARALLEL STREAM ===");
        Map<String, Long> counts = new TreeMap<>();
        for (String course : COURSES) {
            long count = map.values().parallelStream()
                    .filter(value -> value.equals(course)).count();
            counts.put(course, count);
            System.out.println(course + ": " + count + " students");
        }
        long max = counts.values().stream().mapToLong(Long::longValue)
                .max().orElse(0);
        counts.forEach((course, count) -> {
            if (count == max) {
                System.out.println("Most popular course: " + course + " (" + count + ")");
            }
        });
        Set<String> threads = ConcurrentHashMap.newKeySet();
        map.entrySet().parallelStream().forEach(entry -> {
            String thread = Thread.currentThread().getName();
            threads.add(thread);
            System.out.println(entry.getKey() + " -> " + entry.getValue()
                    + " | Thread: " + thread);
        });
        System.out.println("Threads used: " + new TreeSet<>(threads));
        System.out.println("Total students analysed: " + map.size());
    }
}
