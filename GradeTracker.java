public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student(
            "Ahmed", "001", new double[]{85, 90, 80}
        );

        Student s2 = new Student(
            "Hamza", "002", new double[]{75, 80, 70}
        );

        Student s3 = new Student(
            "Usman", "003", new double[]{65, 70, 60}
        );

        Student[] students = {s1, s2, s3};

        for (Student student : students) {
            System.out.println(
                student.name + " - Average: " + student.average()
            );
        }
    }
}
