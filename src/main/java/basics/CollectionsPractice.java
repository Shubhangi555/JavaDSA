/**
 * Day 02: ArrayList (ordered, resizable) and HashMap (unique keys, fast lookup).
 * Practice: list operations and a word counter using getOrDefault.
 * Takeaway: remove(int) removes by index, and get() returns null for a missing key.
 */
package basics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsPractice {

    public static void main(String[] args) {

        // ==========================================
        // PART A: ARRAYLIST
        // ==========================================

        System.out.println("===== PART A: ARRAYLIST =====");

        // 1. Creating an ArrayList using List interface
        List<String> skills = new ArrayList<>();

        // 2. Adding elements
        skills.add("Java");
        skills.add("SQL");
        skills.add("React");
        skills.add("Spring");

        System.out.println("Original List: " + skills);

        // 3. Accessing elements using index
        System.out.println("First Skill: " + skills.get(0));

        // 4. Removing an element by value
        skills.remove("React");

        System.out.println("After Removing React: " + skills);

        // 5. Getting the size of ArrayList
        System.out.println("List Size: " + skills.size());

        // 6. Checking whether an element exists
        System.out.println("Contains SQL: " + skills.contains("SQL"));

        // 7. Looping through ArrayList using for-each
        System.out.println("Skills in Uppercase:");

        for (String skill : skills) {
            System.out.println(skill.toUpperCase());
        }

        // 8. Adding duplicate elements
        skills.add("Java");

        System.out.println("List After Adding Duplicate: " + skills);

        // 9. Removing element by index
        skills.remove(1);

        System.out.println("After Removing Index 1: " + skills);


        // ==========================================
        // PART A BONUS: INTEGER ARRAYLIST
        // ==========================================

        System.out.println("\n===== ARRAYLIST INTEGER BONUS =====");

        List<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        System.out.println("Original Numbers: " + nums);

        // Removes element by index
        nums.remove(1);

        System.out.println("After remove(1): " + nums);

        // Removes element by value
        nums.remove(Integer.valueOf(10));

        System.out.println("After Removing Value 10: " + nums);


        // ==========================================
        // PART B: HASHMAP
        // ==========================================

        System.out.println("\n===== PART B: HASHMAP =====");

        // 1. Creating a HashMap
        Map<String, Integer> marks = new HashMap<>();

        // 2. Adding key-value pairs
        marks.put("Java", 80);
        marks.put("Python", 75);
        marks.put("SQL", 90);

        System.out.println("Original Map: " + marks);

        // 3. Getting value using key
        System.out.println("Java Marks: " + marks.get("Java"));

        // 4. Getting a missing key
        System.out.println("Missing Key: " + marks.get("C++"));

        // 5. Using getOrDefault()
        System.out.println("Safe Default: " + marks.getOrDefault("C++", 0));

        // 6. Checking whether a key exists
        System.out.println("Contains Java: " + marks.containsKey("Java"));

        // 7. Checking whether a value exists
        System.out.println("Contains Marks 90: " + marks.containsValue(90));

        // 8. Updating an existing key
        marks.put("Java", 95);

        System.out.println("After Updating Java: " + marks);

        // 9. Removing an entry
        marks.remove("SQL");

        System.out.println("After Removing SQL: " + marks);

        // 10. Looping through HashMap
        System.out.println("All Map Entries:");

        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }


        // ==========================================
        // PART C: HASHMAP WORD COUNTER
        // ==========================================

        System.out.println("\n===== PART C: WORD COUNTER =====");

        String[] words = {
                "java", "react", "java",
                "spring", "react", "java"
        };

        Map<String, Integer> wordCount = new HashMap<>();

        // Counting word occurrences
        for (String word : words) {

            wordCount.put(
                    word,
                    wordCount.getOrDefault(word, 0) + 1
            );
        }

        System.out.println("Word Frequency: " + wordCount);

        // Printing each word and its count
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }


        // ==========================================
        // PART D: HASHMAP WITHOUT getOrDefault()
        // ==========================================

        System.out.println("\n===== WORD COUNTER USING IF-ELSE =====");

        Map<String, Integer> wordCount2 = new HashMap<>();

        for (String word : words) {

            if (wordCount2.containsKey(word)) {

                wordCount2.put(
                        word,
                        wordCount2.get(word) + 1
                );

            } else {

                wordCount2.put(word, 1);
            }
        }

        System.out.println("Word Frequency: " + wordCount2);


        // ==========================================
        // PART E: HASHMAP NULL TRAP
        // ==========================================

        System.out.println("\n===== NULL TRAP =====");

        // Missing key returns null
        System.out.println("Python Count: " + wordCount.get("python"));

        // Safe alternative
        System.out.println(
                "Python Count Using Default: "
                        + wordCount.getOrDefault("python", 0)
        );


        // ==========================================
        // PART F: ARRAYLIST AND HASHMAP SUMMARY
        // ==========================================

        System.out.println("\n===== SUMMARY =====");

        System.out.println("ArrayList Size: " + skills.size());
        System.out.println("ArrayList Contains Java: " + skills.contains("Java"));

        System.out.println("HashMap Size: " + wordCount.size());
        System.out.println("Java Word Count: " + wordCount.get("java"));

    }
}
