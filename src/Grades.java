import java.util.*;

public class Grades {
    public static void main(String[] args) {

        Map<String, Double> students = new HashMap<>();

        students.put("Rauf",      3.78);
        students.put("Nargiz",    4.00);
        students.put("Nazrin",    3.74);
        students.put("Mirmovsum", 2.00);

        System.out.println("=== Student GPAs ===");
        students.forEach((name, gpa) ->
                System.out.printf("%-10s %.1f%n", name, gpa));

        double maxGpa = Collections.max(students.values());
        System.out.println("\n=== Highest GPA: " + maxGpa + " ===");
        students.entrySet().stream()
                .filter(e -> e.getValue() == maxGpa)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        double avgGpa = students.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
        System.out.printf("%n=== Average GPA: %.2f ===%n", avgGpa);

        long belowAvgCount = students.values().stream()
                .filter(gpa -> gpa < avgGpa)
                .count();
        System.out.println("\n=== Students Below Average GPA ===");
        students.entrySet().stream()
                .filter(e -> e.getValue() < avgGpa)
                .forEach(e -> System.out.printf("%-10s %.1f%n", e.getKey(), e.getValue()));
        System.out.println("Total: " + belowAvgCount + " student(s)");
    }
}