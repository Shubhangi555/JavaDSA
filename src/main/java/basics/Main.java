/**
 * Day 09: Optional, final and immutable classes with defensive copies.
 * Practice: immutable Course, findById with Optional and StudentNotFoundException.
 * Takeaway: final locks the variable, while immutability protects the object.
 */

package basics;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        List<String> originalTopics = new ArrayList<>();
        List<Student> students = List.of(
                new Student(1, "Priya", 85),
                new Student(2, "Asha", 65),
                new Student(3, "Rahul", 90),
                new Student(4, "Amit", 75),
                new Student(5, "Neha", 55),
                new Student(6, "Karan", 90)
        );

        //the names of students with marks above 70, sorted alphabetically, as a List<String>
        List<String> names = students.stream()
                .filter(s -> s.getMarks() > 70)
                .map(Student::getName)
                .sorted()
                .toList();
        System.out.println(names);

        //the average marks of all students
        double average = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);
        System.out.println(average);

        //Count students who scored 90 or more
        long count = students.stream()
                .filter(s -> s.getMarks() >= 90)
                .count();

        System.out.println(count);

        //Find the student with the highest marks
        students.stream()
                .max(Comparator.comparing(Student::getMarks))
                .ifPresent(System.out::println);

        //Check whether any student scored below 60
        boolean result = students.stream()
                .anyMatch(s -> s.getMarks() < 60);

        System.out.println(result);

        // Sort students by name
        // new method using lambdas and comparator

        students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .forEach(System.out::println);

        //Sort by marks in descending order
        students.stream()
                .sorted(Comparator.comparingInt(Student::getMarks).reversed())
                .forEach(System.out::println);

        originalTopics.add("Java");
        originalTopics.add("Spring Boot");
        originalTopics.add("Hibernate");

        Course course = new Course("Java Full Stack", originalTopics);

        originalTopics.add("Microservices");

        System.out.println("Original topics: "+originalTopics);
        System.out.println("Course topics: "+course.getTopics());
    }

}

