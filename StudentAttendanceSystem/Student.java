public class Student extends Person {

    private String course;
    private int year;

    public Student(String id, String name, String department,
                    String course, int year) {

        super(id, name, department);

        this.course = course;
        this.year = year;
    }

    public String getCourse() {
        return course;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String getPersonType() {
        return "Student";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Course: " + course +
                ", Year: " + year;
    }
}