public class Student {
    private String name;
    private String rollNo;
    private double[] marks;

    public Student(String name, String rollNo, double[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public double average() {
        if (marks == null || marks.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double m : marks) {
            sum += m;
        }
        return sum / marks.length;
    }
}
