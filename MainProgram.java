package arraylist.and.object.data.storage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;

class Student {
    int id;
    String name;
    double grade;

    Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + grade);
    }
}

public class MainProgram {

    public static void main(String[] args) {

        /* =========================
           TASK 1: ArrayList Basics
           ========================= */
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("TASK 1: ArrayList Basics");
        System.out.println("Original list: " + numbers);

        System.out.println("Get element at index 2: " + numbers.get(2));

        numbers.set(1, 25);
        System.out.println("After set(): " + numbers);

        System.out.println("Contains 30? " + numbers.contains(30));

        numbers.remove(0);
        System.out.println("After remove(): " + numbers);


        /* =========================
           TASK 2: ArrayList of Objects
           ========================= */
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Anna", 90));
        students.add(new Student(2, "Ben", 85));
        students.add(new Student(3, "Carla", 95));

        System.out.println("\nTASK 2: Student Records");
        displayAllStudents(students);

        // Update Ben's grade
        students.get(1).grade = 88;

        // Remove student by name
        removeStudentByName(students, "Ben");

        System.out.println("\nAfter Update and Remove:");
        displayAllStudents(students);


        /* =========================
           TASK 3: Sorting Objects
           ========================= */
        System.out.println("\nSorted by Grade (Descending):");
        Collections.sort(students, (a, b) -> Double.compare(b.grade, a.grade));
        displayAllStudents(students);

        System.out.println("\nSorted by Name (Alphabetical):");
        Collections.sort(students, (a, b) -> a.name.compareToIgnoreCase(b.name));
        displayAllStudents(students);


        /* =========================
           CHALLENGE DEMO
           ========================= */
        System.out.println("\nChallenge: Sorting Primitive Array");
        int[] arr = {3, 1, 4, 2};
        Arrays.sort(arr);
        System.out.println("Sorted primitive array: " + Arrays.toString(arr));
    }

    // Display all students
    static void displayAllStudents(ArrayList<Student> list) {
        for (Student s : list) {
            s.display();
        }
    }

    // Remove student by name
    static void removeStudentByName(ArrayList<Student> list, String name) {
        list.removeIf(s -> s.name.equalsIgnoreCase(name));
    }
}
