public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "001", new double[]{88.0, 92.0, 85.0});
        Student s2 = new Student("Sara", "002", new double[]{76.0, 81.0, 79.0});
        Student s3 = new Student("Bilal", "003", new double[]{94.0, 90.0, 96.0});

        Student[] students = {s1, s2, s3};
        for (Student s : students) {
            System.out.println(s.getName() + " (" + s.getRollNo() + ") Average: " + s.average());
        }
    }
}
