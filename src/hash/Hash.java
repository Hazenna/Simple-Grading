package hash;

import java.util.*;

public class Hash {

    static Scanner s = new Scanner(System.in);
    //Following Example
    static LinkedHashSet<String> courses = new LinkedHashSet<>();

    public static void add() {
        for (int i = 0; i < 4; i++) {
            int counter = i + 1;
            System.out.print("Enter course " + counter + ": ");
            String courseCode = s.nextLine();
            courses.add(courseCode);
        }
        System.out.println("Courses: " + courses.toString());
    }

    public static void search() {
        System.out.print("Search course: ");
        String searchCourse = s.nextLine();
        if (courses.contains(searchCourse)) {
            System.out.println(searchCourse + " is available.");
        } else {
            System.out.println(searchCourse + " is not available.");
        }
    }

    public static void remove() {
        System.out.print("Remove course: ");
        String courseRemove = s.nextLine();
        if (courses.contains(courseRemove)) {
            courses.remove(courseRemove);
            System.out.println("Courses after removal: " + courses.toString());
        } else {
            System.out.println("No such course.");
        }
    }

    public static void main(String[] args) {
        System.out.println("== HashSet ==");

        //Add
        add();
        System.out.println("");
        //Search
        search();

        //Remove
        remove();
        System.out.println("");

        Hashmap.hashmap();
    }

}
