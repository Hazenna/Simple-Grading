package hash;

import java.util.*;

public class Hashmap {

//Following Example
    public static void hashmap() {
        Map<String, Integer> grades = new LinkedHashMap<>();
        Scanner s = new Scanner(System.in);

        System.out.println("== HashMap ==");

        for (int i = 0; i < 3; i++) {
            int counter = i + 1;
            System.out.print("Enter student " + counter + " name: ");
            String name = s.nextLine();
            System.out.print("Enter " + name + "'s grades: ");
            int studentGrades = s.nextInt();
            s.nextLine();
            grades.put(name, studentGrades);
        }
        System.out.println("Grades: " + grades.toString());

        System.out.println("");

        System.out.print("Search student: ");
        String studentName = s.nextLine();
        if (grades.containsKey(studentName)) {
            System.out.println(studentName + "'s grade: " + grades.get(studentName));
        } else {
            System.out.println("Student not found.");
        }

        System.out.print("Update student: ");
        String studentUpdt = s.nextLine();
        if (grades.containsKey(studentUpdt)) {
            System.out.print("New grade: ");
            int newGrade = s.nextInt();
            s.nextLine();
            grades.replace(studentUpdt, newGrade);
            System.out.println("Grades after update: " + grades.toString());
        } else {
            System.out.println("Student not found.");
        }

        System.out.print("Remove student: ");
        String removeStudent = s.nextLine();
        if (grades.containsKey(removeStudent)) {
            grades.remove(removeStudent);
            System.out.println("Grades after removal: " + grades.toString());
        } else {
            System.out.println("Student not found.");
        }
    }
}
