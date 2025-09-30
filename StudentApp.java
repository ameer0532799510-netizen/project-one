import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class StudentApp {

    private static String name = null, id = null;
    private static int courses = 0;
    private static final List<Integer> marks = new ArrayList<>();
    // Constants for validation and passing mark
    private static final int MAX_C = 5, MIN_M = 0, MAX_M = 100, PASS = 60;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int c = 0;
        do {
            // Consolidated menu display
            System.out.println("\n===========================\nMenu:\n1. Enter Student Details\n2. Enter Marks\n3. Display Marks Info.\n4. Display Student Details\n5. Exit\n===========================");
            System.out.print("Enter your choice: ");
            try {
                c = Integer.parseInt(s.nextLine().trim());
                switch (c) {
                    case 1: enterDetails(s); break;
                    case 2: enterMarks(s); if (!marks.isEmpty()) displayInfo(true); break;
                    case 3: displayInfo(true); break;
                    case 4: displayInfo(false); break;
                    case 5: System.out.println("\nThank you. Goodbye!"); break;
                    default: System.out.println("\nInvalid choice. Enter 1-5.");
                }
            } catch (Exception e) {
                System.out.println("\nInvalid input. Please enter a number.");
            }
        } while (c != 5);
        s.close();
    }

    private static void enterDetails(Scanner s) {
        System.out.println("\n--- Entering Details ---");
        System.out.print("Enter Student Name: ");
        name = toTitleCase(s.nextLine());

        boolean valid = false;
        while (!valid) {
            System.out.print("Enter ID Number (9 digits, starts with 4): ");
            id = s.nextLine().trim();
            if (id.matches("^4\\d{8}$")) valid = true;
            else System.out.println("Error: KKU ID must be 9 digits long and start with '4'.");
        }

        valid = false;
        while (!valid) {
            System.out.print("How many courses last semester (Max " + MAX_C + ")? ");
            try {
                courses = Integer.parseInt(s.nextLine().trim());
                if (courses > 0 && courses <= MAX_C) valid = true;
                else System.out.println("Error: Courses must be between 1 and " + MAX_C + ".");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a number.");
            }
        }
        marks.clear();
        System.out.println("Details saved. You can now enter marks.");
    }

    private static String toTitleCase(String input) {
        if (input == null || input.isEmpty()) return "";
        String[] words = input.trim().split("\\s+");
        StringBuilder tc = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) {
                tc.append(Character.toTitleCase(w.charAt(0))).append(w.substring(1).toLowerCase()).append(" ");
            }
        }
        return tc.toString().trim();
    }

    private static void enterMarks(Scanner s) {
        if (id == null || courses == 0) { System.out.println("\nError: Enter student details (Option 1) first."); return; }
        System.out.println("\n--- Entering Marks ---");
        marks.clear(); 
        for (int i = 0; i < courses; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("Mark for Course " + (i + 1) + " (" + MIN_M + "-" + MAX_M + "): ");
                try {
                    int m = Integer.parseInt(s.nextLine().trim());
                    if (m >= MIN_M && m <= MAX_M) { marks.add(m); valid = true; } 
                    else System.out.println("Error: Mark must be between " + MIN_M + " and " + MAX_M + ". Try again.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid input. Enter a whole number.");
                }
            }
        }
        System.out.println("Marks recorded.");
    }

    private static void displayInfo(boolean summaryOnly) {
        if (marks.isEmpty()) { System.out.println("\nError: Enter marks (Option 2) first."); return; }

        // Calculate summary stats
        int total = marks.stream().mapToInt(Integer::intValue).sum();
        double avg = (double) total / courses;
        int max = Collections.max(marks);
        int min = Collections.min(marks);

        if (summaryOnly) {
            System.out.println("\n--- Marks Info (Option 3) ---");
            System.out.println("All Marks: " + marks + "\nTotal Marks: " + total);
            System.out.printf("Average Mark: %.2f\nMaximum Mark: %d\nMinimum Mark: %d\nOverall Status: %s\n", avg, max, min, (avg >= PASS ? "Pass" : "Fail"));
            return;
        }

        // Option 4: Display Student and Detailed Marks
        System.out.println("\n--- Student Details (Option 4) ---\nName: " + name + "\nKKU ID: " + id);
        System.out.printf("Avg: %.2f\n", avg); 
        System.out.println("===========================\n#     MARK  P/F   MIN/MAX\n===========================");

        for (int i = 0; i < marks.size(); i++) {
            int m = marks.get(i);
            String pf = (m >= PASS) ? "Pass" : "Fail";
            // Determine Min/Max flag for display
            String minMax = (m == max && m == min) ? "Min/Max" : (m == max ? "Max" : (m == min ? "Min" : ""));
            System.out.printf("%-5d %-5d %-5s %-5s\n", (i + 1), m, pf, minMax);
        }
        System.out.println("===========================");
    }
}
