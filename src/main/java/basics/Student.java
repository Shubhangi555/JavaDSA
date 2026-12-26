/**
 * Day 07: HashSet uniqueness, equals()/hashCode(), Comparable and Comparator.
 * Practice: Student equality by id, sorted by marks and then by name.
 * Takeaway: override equals() and hashCode() together using the same fields.
 */

package basics;

import java.util.*;

public class Student implements Comparable<Student> {
    private final int id;
    private final String name;
    private final int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student student = (Student) obj;

        return this.id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();

        Student s1 = new Student(1, "Asha", 80);
        Student s2 = new Student(1, "Asha", 80);
        Student s3 = new Student(2, "Rahul", 90);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println(s1.equals(s2));
        System.out.println(s1.compareTo(s2) == 0);
        System.out.println("HashSet size: " + students.size());

        for (Student student : students) {
            System.out.println(student);
        }
        List<Student> studentssorting = new ArrayList<>();

        studentssorting.add(new Student(1, "Priya", 85));
        studentssorting.add(new Student(2, "Asha", 65));
        studentssorting.add(new Student(3, "Rahul", 90));
        studentssorting.add(new Student(4, "Amit", 75));

        // Part 1: Comparable - Sort by marks
        Collections.sort(studentssorting);

        System.out.println("Sorting by marks:");

        for (Student student : studentssorting) {
            System.out.println(student);
        }

        // Part 2: Comparator - Sort by name
        studentssorting.sort(
                (student1, student2) -> student1.getName().compareTo(student2.getName())
        );

        System.out.println("sorting by name");

        for (Student student : studentssorting) {
            System.out.println(student);
        }

    }
}
