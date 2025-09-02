package iuh.fit.se;

import java.util.*;

/**
 * @description: Manage a list of courses (array-based). Support add/remove/search/sort/statistics
 */
public class CourseList {
    private final Course[] courses;
    private int count;

    public CourseList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        }
        this.courses = new Course[capacity];
        this.count = 0;
    }

    public int size() { return count; }
    public int capacity() { return courses.length; }

    private int indexOfId(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    public void add(Course c) {
        if (c == null) throw new IllegalArgumentException("Course is null");
        if (indexOfId(c.getId()) >= 0) throw new IllegalArgumentException("Course id already exists");
        if (count >= courses.length) throw new IllegalStateException("Course list is full");
        courses[count++] = c;
    }

    public Course[] getAll() {
        return Arrays.copyOf(courses, count);
    }

    public boolean removeById(String id) {
        int idx = indexOfId(id);
        if (idx < 0) return false;
        for (int i = idx; i < count - 1; i++) courses[i] = courses[i + 1];
        courses[--count] = null;
        return true;
    }

    public Course findById(String id) {
        int idx = indexOfId(id);
        return (idx < 0) ? null : courses[idx];
    }

    public Course[] findByTitle(String keyword) {
        if (keyword == null) return null;
        String k = keyword.toLowerCase();
        ArrayList<Course> rs = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(k)) rs.add(courses[i]);
        }
        return rs.isEmpty() ? null : rs.toArray(new Course[0]);
    }

    public Course[] findByDepartment(String dept) {
        if (dept == null) return null;
        String d = dept.toLowerCase();
        ArrayList<Course> rs = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().toLowerCase().equals(d)) rs.add(courses[i]);
        }
        return rs.isEmpty() ? null : rs.toArray(new Course[0]);
    }

    public Course[] sortByTitle() {
        Course[] copy = getAll();
        Arrays.sort(copy, (a, b) -> String.CASE_INSENSITIVE_ORDER.compare(a.getTitle(), b.getTitle()));
        return copy;
    }

    public Course[] findMaxCredit() {
        if (count == 0) return new Course[0];
        int max = courses[0].getCredit();
        for (int i = 1; i < count; i++) max = Math.max(max, courses[i].getCredit());
        ArrayList<Course> rs = new ArrayList<>();
        for (int i = 0; i < count; i++) if (courses[i].getCredit() == max) rs.add(courses[i]);
        return rs.toArray(new Course[0]);
    }

    public String[] departmentsWithMostCourses() {
        if (count == 0) return new String[0];
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < count; i++) {
            String d = courses[i].getDepartment();
            map.put(d, map.getOrDefault(d, 0) + 1);
        }
        int max = 0;
        for (int v : map.values()) max = Math.max(max, v);
        ArrayList<String> rs = new ArrayList<>();
        for (Map.Entry<String, Integer> e : map.entrySet()) if (e.getValue() == max) rs.add(e.getKey());
        Collections.sort(rs, String.CASE_INSENSITIVE_ORDER);
        return rs.toArray(new String[0]);
    }
}
