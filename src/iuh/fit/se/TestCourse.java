package iuh.fit.se;

import java.util.Scanner;
/**
 * @description: Console menu app to manage CourseList (add/remove/search/sort/statistics/print columns)
 */

public class TestCourse {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter initial capacity (n > 0): ");
        int n = readInt();
        CourseList list;
        try {
            list = new CourseList(n);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        int choice;
        do {
            menu();
            choice = readInt();
            switch (choice) {
                case 1 -> addCourseUI(list);
                case 2 -> printCourses(list.getAll(), "ALL COURSES");
                case 3 -> removeUI(list);
                case 4 -> findByIdUI(list);
                case 5 -> searchByTitleUI(list);
                case 6 -> searchByDeptUI(list);
                case 7 -> printCourses(list.sortByTitle(), "SORTED BY TITLE (COPY)");
                case 8 -> printCourses(list.findMaxCredit(), "COURSES WITH MAX CREDIT");
                case 9 -> deptMostUI(list);
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }

    private static void menu() {
        System.out.println("\n===== COURSE MENU =====");
        System.out.println("1. Add a course");
        System.out.println("2. Show all courses");
        System.out.println("3. Remove by id");
        System.out.println("4. Find by id");
        System.out.println("5. Search by title (contains)");
        System.out.println("6. Search by department (exact)");
        System.out.println("7. Sort by title (return copy)");
        System.out.println("8. Find courses with max credit");
        System.out.println("9. Department(s) with most courses");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void addCourseUI(CourseList list) {
        try {
            System.out.print("ID (letters/digits, >=3): ");
            String id = sc.next().trim();
            sc.nextLine(); // consume rest of id line
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Credit (>0): ");
            int credit = readInt();
            sc.nextLine(); // <-- quan trọng: tiêu thụ newline sau nextInt()
            System.out.print("Department: ");
            String dept = sc.nextLine();

            list.add(new Course(id, title, credit, dept));
            System.out.println("Added.");
        } catch (Exception e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }

    private static void removeUI(CourseList list) {
        System.out.print("Enter id to remove: ");
        String id = sc.next().trim();
        boolean ok = list.removeById(id);
        System.out.println(ok ? "Removed." : "ID not found.");
    }

    private static void findByIdUI(CourseList list) {
        System.out.print("Enter id to find: ");
        String id = sc.next().trim();
        Course c = list.findById(id);
        if (c == null) System.out.println("Not found.");
        else printHeaderAndRow(c);
    }

    private static void searchByTitleUI(CourseList list) {
        System.out.print("Keyword: ");
        sc.nextLine(); // clear
        String kw = sc.nextLine();
        printCourses(list.findByTitle(kw), "SEARCH BY TITLE");
    }

    private static void searchByDeptUI(CourseList list) {
        System.out.print("Department: ");
        sc.nextLine(); // clear
        String dept = sc.nextLine();
        printCourses(list.findByDepartment(dept), "SEARCH BY DEPARTMENT");
    }

    private static void deptMostUI(CourseList list) {
        String[] ds = list.departmentsWithMostCourses();
        if (ds.length == 0) {
            System.out.println("No data.");
        } else {
            System.out.print("Department(s) with most courses: ");
            for (int i = 0; i < ds.length; i++) {
                if (i > 0) System.out.print(", ");
                System.out.print(ds[i]);
            }
            System.out.println();
        }
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter an integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static void printCourses(Course[] arr, String title) {
        if (arr == null || arr.length == 0) {
            System.out.println(title + ": (empty)");
            return;
        }
        System.out.println("\n" + title);
        System.out.printf("%-10s %-28s %-6s %-18s%n", "ID", "TITLE", "CRED", "DEPARTMENT");
        System.out.println("--------------------------------------------------------------------");
        for (Course c : arr) System.out.println(c.toString());
    }

    private static void printHeaderAndRow(Course c) {
        System.out.printf("%-10s %-28s %-6s %-18s%n", "ID", "TITLE", "CRED", "DEPARTMENT");
        System.out.println("--------------------------------------------------------------------");
        System.out.println(c.toString());
    }
}
